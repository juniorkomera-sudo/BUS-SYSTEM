# ================================
# Bus System - Dockerfile
# ================================

# Stage 1: Build - compile Java source code
FROM openjdk:25-jdk-slim AS builder

WORKDIR /app

# Copy source files
COPY src/ ./src/
COPY MANIFEST.MF ./

# Compile all Java source files
RUN mkdir -p out/corestructure && \
    find src -name "*.java" -print | xargs javac -d out/ && \
    echo "Main-Class: corestructure.Main" > META-INF/MANIFEST.MF || true

# Create the JAR from compiled classes
RUN mkdir -p META-INF && \
    echo "Manifest-Version: 1.0" > META-INF/MANIFEST.MF && \
    echo "Main-Class: corestructure.Main" >> META-INF/MANIFEST.MF && \
    echo "" >> META-INF/MANIFEST.MF && \
    cd out && jar cfm ../bus-system.jar ../META-INF/MANIFEST.MF corestructure/

# Stage 2: Run - lightweight runtime image
FROM openjdk:25-jdk-slim

WORKDIR /app

# Copy the JAR from builder stage
COPY --from=builder /app/bus-system.jar .

# Run the application
CMD ["java", "-jar", "bus-system.jar"]
