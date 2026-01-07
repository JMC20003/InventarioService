-- =====================================================
-- SISTEMA DE INVENTARIOS MULTI-EMPRESA
-- Modelo de Base de Datos Escalable - PostgreSQL
-- =====================================================

-- MÓDULO: CONFIGURACIÓN GENERAL
-- =====================================================

-- Crear tipos ENUM para PostgreSQL
CREATE TYPE tipo_negocio_enum AS ENUM ('RESTAURANTE', 'BOTICA', 'BODEGA', 'BAR', 'OTRO');
CREATE TYPE tipo_almacen_enum AS ENUM ('PRINCIPAL', 'SECUNDARIO', 'TRANSITO', 'CUARENTENA');
CREATE TYPE tipo_unidad_enum AS ENUM ('PESO', 'VOLUMEN', 'LONGITUD', 'UNIDAD', 'OTRO');
CREATE TYPE tipo_movimiento_enum AS ENUM ('ENTRADA', 'SALIDA', 'AJUSTE', 'TRANSFERENCIA');
CREATE TYPE estado_movimiento_enum AS ENUM ('PENDIENTE', 'APROBADO', 'RECHAZADO', 'COMPLETADO', 'ANULADO');
CREATE TYPE operacion_auditoria_enum AS ENUM ('INSERT', 'UPDATE', 'DELETE');

-- Tabla de empresas/negocios
CREATE TABLE empresa (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(200) NOT NULL,
    tipo_negocio tipo_negocio_enum NOT NULL,
    ruc VARCHAR(20) UNIQUE,
    direccion TEXT,
    telefono VARCHAR(20),
    email VARCHAR(100),
    activo BOOLEAN DEFAULT TRUE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tabla de sucursales
CREATE TABLE sucursal (
    id BIGSERIAL PRIMARY KEY,
    empresa_id BIGINT NOT NULL,
    nombre VARCHAR(200) NOT NULL,
    codigo VARCHAR(50) UNIQUE NOT NULL,
    direccion TEXT,
    telefono VARCHAR(20),
    es_principal BOOLEAN DEFAULT FALSE,
    activo BOOLEAN DEFAULT TRUE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_sucursal_empresa FOREIGN KEY (empresa_id) REFERENCES empresa(id)
);

-- Tabla de almacenes/bodegas por sucursal
CREATE TABLE almacen (
    id BIGSERIAL PRIMARY KEY,
    sucursal_id BIGINT NOT NULL,
    nombre VARCHAR(200) NOT NULL,
    codigo VARCHAR(50) NOT NULL,
    tipo tipo_almacen_enum DEFAULT 'PRINCIPAL',
    descripcion TEXT,
    capacidad_maxima DECIMAL(10,2),
    unidad_capacidad VARCHAR(20),
    activo BOOLEAN DEFAULT TRUE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_almacen_sucursal FOREIGN KEY (sucursal_id) REFERENCES sucursal(id),
    CONSTRAINT uk_almacen_codigo UNIQUE (sucursal_id, codigo)
);

-- MÓDULO: CATEGORIZACIÓN DE PRODUCTOS
-- =====================================================

-- Tabla de categorías (jerárquica)
CREATE TABLE categoria (
    id BIGSERIAL PRIMARY KEY,
    empresa_id BIGINT NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    descripcion TEXT,
    categoria_padre_id BIGINT,
    nivel INT DEFAULT 1,
    activo BOOLEAN DEFAULT TRUE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_categoria_empresa FOREIGN KEY (empresa_id) REFERENCES empresa(id),
    CONSTRAINT fk_categoria_padre FOREIGN KEY (categoria_padre_id) REFERENCES categoria(id)
);

-- Tabla de unidades de medida
CREATE TABLE unidad_medida (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL UNIQUE,
    abreviatura VARCHAR(10) NOT NULL UNIQUE,
    tipo tipo_unidad_enum NOT NULL,
    activo BOOLEAN DEFAULT TRUE
);

-- MÓDULO: PRODUCTOS
-- =====================================================

-- Tabla principal de productos
CREATE TABLE producto (
    id BIGSERIAL PRIMARY KEY,
    empresa_id BIGINT NOT NULL,
    categoria_id BIGINT,
    codigo_interno VARCHAR(100) NOT NULL,
    codigo_barras VARCHAR(100),
    nombre VARCHAR(200) NOT NULL,
    descripcion TEXT,
    unidad_medida_id BIGINT NOT NULL,

    -- Características específicas según tipo de negocio
    es_perecedero BOOLEAN DEFAULT FALSE,
    requiere_lote BOOLEAN DEFAULT FALSE,
    requiere_serie BOOLEAN DEFAULT FALSE,
    requiere_vencimiento BOOLEAN DEFAULT FALSE,
    requiere_receta BOOLEAN DEFAULT FALSE, -- Para boticas
    es_controlado BOOLEAN DEFAULT FALSE, -- Para medicamentos o bebidas alcohólicas

    -- Control de stock
    stock_minimo DECIMAL(10,2) DEFAULT 0,
    stock_maximo DECIMAL(10,2),
    punto_reorden DECIMAL(10,2),

    -- Precios
    precio_compra DECIMAL(10,2),
    precio_venta DECIMAL(10,2),
    margen_utilidad DECIMAL(5,2),

    -- Estado y trazabilidad
    activo BOOLEAN DEFAULT TRUE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    usuario_creacion VARCHAR(100),

    CONSTRAINT fk_producto_empresa FOREIGN KEY (empresa_id) REFERENCES empresa(id),
    CONSTRAINT fk_producto_categoria FOREIGN KEY (categoria_id) REFERENCES categoria(id),
    CONSTRAINT fk_producto_unidad FOREIGN KEY (unidad_medida_id) REFERENCES unidad_medida(id),
    CONSTRAINT uk_producto_codigo UNIQUE (empresa_id, codigo_interno)
);

-- Crear índices para producto
CREATE INDEX idx_producto_codigo_barras ON producto(codigo_barras);
CREATE INDEX idx_producto_nombre ON producto(nombre);
CREATE INDEX idx_producto_empresa ON producto(empresa_id, activo);

-- Tabla de imágenes de productos
CREATE TABLE producto_imagen (
    id BIGSERIAL PRIMARY KEY,
    producto_id BIGINT NOT NULL,
    url_imagen VARCHAR(500) NOT NULL,
    es_principal BOOLEAN DEFAULT FALSE,
    orden INT DEFAULT 0,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_producto_imagen FOREIGN KEY (producto_id) REFERENCES producto(id) ON DELETE CASCADE
);

-- Tabla de productos compuestos (recetas, combos, kits)
CREATE TABLE producto_compuesto (
    id BIGSERIAL PRIMARY KEY,
    producto_padre_id BIGINT NOT NULL,
    producto_hijo_id BIGINT NOT NULL,
    cantidad DECIMAL(10,3) NOT NULL,
    unidad_medida_id BIGINT NOT NULL,
    es_opcional BOOLEAN DEFAULT FALSE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_producto_compuesto_padre FOREIGN KEY (producto_padre_id) REFERENCES producto(id),
    CONSTRAINT fk_producto_compuesto_hijo FOREIGN KEY (producto_hijo_id) REFERENCES producto(id),
    CONSTRAINT fk_producto_compuesto_unidad FOREIGN KEY (unidad_medida_id) REFERENCES unidad_medida(id)
);

-- MÓDULO: INVENTARIO Y STOCK
-- =====================================================

-- Tabla de inventario por almacén
CREATE TABLE inventario (
    id BIGSERIAL PRIMARY KEY,
    producto_id BIGINT NOT NULL,
    almacen_id BIGINT NOT NULL,
    cantidad_disponible DECIMAL(10,3) DEFAULT 0,
    cantidad_reservada DECIMAL(10,3) DEFAULT 0,
    cantidad_en_transito DECIMAL(10,3) DEFAULT 0,
    costo_promedio DECIMAL(10,2) DEFAULT 0,
    fecha_ultima_entrada TIMESTAMP,
    fecha_ultima_salida TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_inventario_producto FOREIGN KEY (producto_id) REFERENCES producto(id),
    CONSTRAINT fk_inventario_almacen FOREIGN KEY (almacen_id) REFERENCES almacen(id),
    CONSTRAINT uk_inventario UNIQUE (producto_id, almacen_id)
);

-- Crear índice para inventario
CREATE INDEX idx_inventario_producto ON inventario(producto_id);

-- Tabla de lotes (para productos que requieren control de lote)
CREATE TABLE lote (
    id BIGSERIAL PRIMARY KEY,
    producto_id BIGINT NOT NULL,
    almacen_id BIGINT NOT NULL,
    numero_lote VARCHAR(100) NOT NULL,
    fecha_fabricacion DATE,
    fecha_vencimiento DATE,
    cantidad_inicial DECIMAL(10,3) NOT NULL,
    cantidad_actual DECIMAL(10,3) NOT NULL,
    costo_unitario DECIMAL(10,2),
    proveedor_id BIGINT,
    activo BOOLEAN DEFAULT TRUE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_lote_producto FOREIGN KEY (producto_id) REFERENCES producto(id),
    CONSTRAINT fk_lote_almacen FOREIGN KEY (almacen_id) REFERENCES almacen(id),
    CONSTRAINT uk_lote UNIQUE (producto_id, almacen_id, numero_lote)
);

-- Crear índice para lote
CREATE INDEX idx_lote_vencimiento ON lote(fecha_vencimiento);
CREATE INDEX idx_lote_vencimiento_activo ON lote(fecha_vencimiento, activo);

-- MÓDULO: MOVIMIENTOS DE INVENTARIO
-- =====================================================

-- Tabla de tipos de movimiento
CREATE TABLE tipo_movimiento (
    id BIGSERIAL PRIMARY KEY,
    codigo VARCHAR(50) NOT NULL UNIQUE,
    nombre VARCHAR(100) NOT NULL,
    tipo tipo_movimiento_enum NOT NULL,
    afecta_costo BOOLEAN DEFAULT TRUE,
    requiere_aprobacion BOOLEAN DEFAULT FALSE,
    activo BOOLEAN DEFAULT TRUE
);

-- Tabla cabecera de movimientos
CREATE TABLE movimiento (
    id BIGSERIAL PRIMARY KEY,
    empresa_id BIGINT NOT NULL,
    tipo_movimiento_id BIGINT NOT NULL,
    almacen_origen_id BIGINT,
    almacen_destino_id BIGINT,
    numero_documento VARCHAR(100),
    fecha_movimiento TIMESTAMP NOT NULL,
    estado estado_movimiento_enum DEFAULT 'PENDIENTE',
    motivo TEXT,
    observaciones TEXT,
    total DECIMAL(12,2) DEFAULT 0,
    usuario_creacion VARCHAR(100),
    usuario_aprobacion VARCHAR(100),
    fecha_aprobacion TIMESTAMP,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_movimiento_empresa FOREIGN KEY (empresa_id) REFERENCES empresa(id),
    CONSTRAINT fk_movimiento_tipo FOREIGN KEY (tipo_movimiento_id) REFERENCES tipo_movimiento(id),
    CONSTRAINT fk_movimiento_almacen_origen FOREIGN KEY (almacen_origen_id) REFERENCES almacen(id),
    CONSTRAINT fk_movimiento_almacen_destino FOREIGN KEY (almacen_destino_id) REFERENCES almacen(id)
);

-- Crear índices para movimiento
CREATE INDEX idx_movimiento_fecha ON movimiento(fecha_movimiento);
CREATE INDEX idx_movimiento_estado ON movimiento(estado);
CREATE INDEX idx_movimiento_fecha_estado ON movimiento(fecha_movimiento, estado);

-- Tabla detalle de movimientos
CREATE TABLE movimiento_detalle (
    id BIGSERIAL PRIMARY KEY,
    movimiento_id BIGINT NOT NULL,
    producto_id BIGINT NOT NULL,
    lote_id BIGINT,
    cantidad DECIMAL(10,3) NOT NULL,
    unidad_medida_id BIGINT NOT NULL,
    costo_unitario DECIMAL(10,2),
    precio_unitario DECIMAL(10,2),
    subtotal DECIMAL(12,2),
    observaciones TEXT,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_movimiento_detalle_movimiento FOREIGN KEY (movimiento_id) REFERENCES movimiento(id),
    CONSTRAINT fk_movimiento_detalle_producto FOREIGN KEY (producto_id) REFERENCES producto(id),
    CONSTRAINT fk_movimiento_detalle_lote FOREIGN KEY (lote_id) REFERENCES lote(id),
    CONSTRAINT fk_movimiento_detalle_unidad FOREIGN KEY (unidad_medida_id) REFERENCES unidad_medida(id)
);

-- MÓDULO: PROVEEDORES
-- =====================================================

-- Tabla de proveedores
CREATE TABLE proveedor (
    id BIGSERIAL PRIMARY KEY,
    empresa_id BIGINT NOT NULL,
    ruc VARCHAR(20),
    razon_social VARCHAR(200) NOT NULL,
    nombre_comercial VARCHAR(200),
    direccion TEXT,
    telefono VARCHAR(20),
    email VARCHAR(100),
    contacto_nombre VARCHAR(100),
    contacto_telefono VARCHAR(20),
    dias_credito INT DEFAULT 0,
    limite_credito DECIMAL(12,2),
    activo BOOLEAN DEFAULT TRUE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_proveedor_empresa FOREIGN KEY (empresa_id) REFERENCES empresa(id)
);

-- Relación productos-proveedores
CREATE TABLE producto_proveedor (
    id BIGSERIAL PRIMARY KEY,
    producto_id BIGINT NOT NULL,
    proveedor_id BIGINT NOT NULL,
    codigo_proveedor VARCHAR(100),
    precio_compra DECIMAL(10,2),
    tiempo_entrega_dias INT,
    cantidad_minima DECIMAL(10,2),
    es_preferido BOOLEAN DEFAULT FALSE,
    activo BOOLEAN DEFAULT TRUE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_producto_proveedor_producto FOREIGN KEY (producto_id) REFERENCES producto(id),
    CONSTRAINT fk_producto_proveedor_proveedor FOREIGN KEY (proveedor_id) REFERENCES proveedor(id),
    CONSTRAINT uk_producto_proveedor UNIQUE (producto_id, proveedor_id)
);

-- MÓDULO: AUDITORÍA Y TRAZABILIDAD
-- =====================================================

-- Tabla de auditoría de cambios
CREATE TABLE auditoria (
    id BIGSERIAL PRIMARY KEY,
    tabla VARCHAR(100) NOT NULL,
    registro_id BIGINT NOT NULL,
    operacion operacion_auditoria_enum NOT NULL,
    datos_anteriores JSONB,
    datos_nuevos JSONB,
    usuario VARCHAR(100),
    fecha_operacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    ip_address VARCHAR(45)
);

-- Crear índices para auditoría
CREATE INDEX idx_auditoria_tabla_registro ON auditoria(tabla, registro_id);
CREATE INDEX idx_auditoria_fecha ON auditoria(fecha_operacion);

-- =====================================================
-- TRIGGERS PARA ACTUALIZACIÓN AUTOMÁTICA DE TIMESTAMPS
-- =====================================================

-- Función para actualizar fecha_actualizacion
CREATE OR REPLACE FUNCTION actualizar_fecha_actualizacion()
RETURNS TRIGGER AS $$
BEGIN
    NEW.fecha_actualizacion = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

-- Trigger para empresa
CREATE TRIGGER trigger_empresa_actualizacion
    BEFORE UPDATE ON empresa
    FOR EACH ROW
    EXECUTE FUNCTION actualizar_fecha_actualizacion();

-- Trigger para producto
CREATE TRIGGER trigger_producto_actualizacion
    BEFORE UPDATE ON producto
    FOR EACH ROW
    EXECUTE FUNCTION actualizar_fecha_actualizacion();

-- Trigger para inventario
CREATE TRIGGER trigger_inventario_actualizacion
    BEFORE UPDATE ON inventario
    FOR EACH ROW
    EXECUTE FUNCTION actualizar_fecha_actualizacion();

-- =====================================================
-- DATOS INICIALES
-- =====================================================

-- Insertar unidades de medida básicas
INSERT INTO unidad_medida (nombre, abreviatura, tipo) VALUES
('Unidad', 'UND', 'UNIDAD'),
('Kilogramo', 'KG', 'PESO'),
('Gramo', 'GR', 'PESO'),
('Litro', 'LT', 'VOLUMEN'),
('Mililitro', 'ML', 'VOLUMEN'),
('Caja', 'CJA', 'UNIDAD'),
('Docena', 'DOC', 'UNIDAD'),
('Paquete', 'PAQ', 'UNIDAD'),
('Bolsa', 'BLS', 'UNIDAD'),
('Metro', 'MT', 'LONGITUD');

-- Insertar tipos de movimiento básicos
INSERT INTO tipo_movimiento (codigo, nombre, tipo, afecta_costo, requiere_aprobacion) VALUES
('COMPRA', 'Compra a Proveedor', 'ENTRADA', TRUE, FALSE),
('VENTA', 'Venta', 'SALIDA', TRUE, FALSE),
('AJUSTE_ENTRADA', 'Ajuste por Entrada', 'ENTRADA', TRUE, TRUE),
('AJUSTE_SALIDA', 'Ajuste por Salida', 'SALIDA', TRUE, TRUE),
('TRANSFERENCIA', 'Transferencia entre Almacenes', 'TRANSFERENCIA', FALSE, TRUE),
('DEVOLUCION_COMPRA', 'Devolución a Proveedor', 'SALIDA', TRUE, FALSE),
('DEVOLUCION_VENTA', 'Devolución de Cliente', 'ENTRADA', TRUE, FALSE),
('MERMA', 'Merma o Pérdida', 'SALIDA', TRUE, TRUE),
('INVENTARIO_INICIAL', 'Inventario Inicial', 'ENTRADA', TRUE, TRUE),
('PRODUCCION', 'Producción Interna', 'ENTRADA', TRUE, FALSE),
('CONSUMO_INTERNO', 'Consumo Interno', 'SALIDA', TRUE, FALSE);

-- =====================================================
-- COMENTARIOS EN LAS TABLAS (DOCUMENTACIÓN)
-- =====================================================

COMMENT ON TABLE empresa IS 'Tabla principal de empresas/negocios del sistema';
COMMENT ON TABLE sucursal IS 'Sucursales o puntos de venta de cada empresa';
COMMENT ON TABLE almacen IS 'Almacenes o bodegas físicas por sucursal';
COMMENT ON TABLE categoria IS 'Categorías jerárquicas de productos';
COMMENT ON TABLE producto IS 'Catálogo maestro de productos';
COMMENT ON TABLE inventario IS 'Stock actual de productos por almacén';
COMMENT ON TABLE lote IS 'Control de lotes y vencimientos de productos';
COMMENT ON TABLE movimiento IS 'Cabecera de movimientos de inventario';
COMMENT ON TABLE movimiento_detalle IS 'Detalle de productos por movimiento';
COMMENT ON TABLE proveedor IS 'Proveedores de la empresa';
COMMENT ON TABLE auditoria IS 'Log de auditoría de operaciones del sistema';