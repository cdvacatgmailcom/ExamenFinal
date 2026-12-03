# Guía rápida de GitHub (para el equipo de 4)

1. Una persona crea el repositorio en GitHub y agrega a los otros 3 como colaboradores.
2. Cada integrante: `git clone <URL>`.
3. Reparto sugerido (ver tabla del README): cada quien trabaja sus clases **y sus pruebas**.
4. Para evidenciar TDD, en cada funcionalidad haga primero un commit con la prueba
   (`test: tablero cuenta minas adyacentes`) y luego otro con la implementación
   (`feat: conteo de minas adyacentes`).
5. Cada integrante necesita al menos 2 commits en fechas distintas:
   ```
   git add .
   git commit -m "mensaje claro"
   git pull --rebase
   git push
   ```
6. Verifique en GitHub > Insights > Contributors que los 4 aparezcan.
   Configure su identidad antes: `git config user.name "Nombre"` y `git config user.email "correo@ups.edu.ec"`.
