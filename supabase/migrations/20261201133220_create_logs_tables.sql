-- Tabla para registrar los inicios de sesión
CREATE TABLE IF NOT EXISTS login_logs (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    username TEXT NOT NULL,
    login_time TIMESTAMP WITH TIME ZONE DEFAULT NOW(),
    status TEXT NOT NULL
);

-- Tabla para registrar el historial de detecciones del Arduino
CREATE TABLE IF NOT EXISTS detections (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    detection_time TIMESTAMP WITH TIME ZONE DEFAULT NOW(),
    counter_value INTEGER NOT NULL,
    source TEXT DEFAULT 'arduino'
);
