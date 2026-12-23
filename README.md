# JZ HR Pro — Profesional (demostración)
Java 17. Diez módulos (incluye Citas) de registros, panel, búsqueda, edición, eliminación con confirmación, exportación CSV y vista de impresión para guardar como PDF desde el navegador.
## Ejecutar en Mac
Desde la carpeta del proyecto:
```
javac -encoding UTF-8 *.java
java Main
```
Abrir http://localhost:8080. Usuario admin; contraseña JZDemo2026.
Datos de prueba en ~/JZ-HR-Pro/data; respaldos en ~/JZ-HR-Pro/backups.
## Windows
Ver WINDOWS-INSTALADOR.md. El instalador se genera en GitHub Actions; aún requiere prueba en Windows.
## Licencias
LICENCIA-DEMO.txt: evaluación con datos ficticios.
LICENCIA-COMERCIAL-BORRADOR.txt: plantilla de acuerdo para revisión; no activa licencias automáticamente.
## Limitaciones
Prototipo local, no listo para producción. No usar datos reales. Nómina manual; documentos son referencias. Antes de vender, revisar permisos, privacidad, seguridad, concurrencia, respaldo, pruebas y condiciones legales. La impresión a PDF depende del navegador. CSV es compatible con Excel, no es XLSX.

## Citas
Registro de empleado, correo, fecha, hora, motivo y estado. No envía correos automáticamente.

## Reportes y capacitación
Reportes muestra un resumen de cantidades y enlaces de exportación CSV por módulo; permite guardar fichas de reportes. Capacitación registra empleado, curso, fecha, estado e instructor. Los registros son manuales. Sigue siendo un prototipo local con datos ficticios; probar antes de uso real.
