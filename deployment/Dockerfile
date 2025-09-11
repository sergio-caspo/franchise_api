FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

# Copia el archivo JAR al contenedor.
COPY target/*.jar /app/FranchiseApi.jar

# Define una variables de entorno.
# -Xshareclasses: Mejora el tiempo de inicio al compartir clases entre JVMs.
# -XX:+UseContainerSupport: Permite que la JVM detecte y use los límites de memoria y CPU del contenedor.
# -XX:MaxRAMPercentage: Limita el uso de memoria de la JVM a un porcentaje de la memoria total del contenedor.
# -Djava.security.egd: Acelera la generación de números aleatorios, útil para seguridad.
ENV JAVA_OPTS="-Xshareclasses:name=cacheapp,cacheDir=/cache,nonfatal -XX:+UseContainerSupport -XX:MaxRAMPercentage=70 -Djava.security.egd=file:/dev/./urandom"

VOLUME /cache

# Crea un usuario apuser.
RUN addgroup -S appgroup && adduser -S appuser -G appgroup
USER appuser

# ejecutar app cuando el conetenero inicie.
# "sh -c" permite pasar argumentos a Java a través de la variable de entorno JAVA_OPTS.
ENTRYPOINT [ "sh", "-c", "java $JAVA_OPTS -jar FranchiseApi.jar" ]