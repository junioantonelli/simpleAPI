############################
# --- ESTÁGIO 1: Build --- #
############################
FROM ghcr.io/graalvm/native-image-community:25 AS builder

# O segredo aqui é instalar o zlib-static de forma que o compilador o encontre
RUN microdnf install -y zlib-static || microdnf install -y zlib-ng-compat-static

WORKDIR /build
COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .
RUN chmod +x mvnw && ./mvnw dependency:go-offline

COPY src src

RUN ./mvnw -Pnative native:compile -DskipTests \
    -Dnative.buildArgs="--static --libc=glibc"




###################################
# --- ESTÁGIO 2: Imagem Final --- #
###################################
FROM debian:stable-slim


WORKDIR /app
COPY --from=builder /build/target/simpleAPI .


USER 65532:65532
ENTRYPOINT ["./simpleAPI"]
