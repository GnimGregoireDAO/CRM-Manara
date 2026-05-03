FROM eclipse-temurin:21-jdk

# Installer uniquement les outils nécessaires pour Maven et MySQL
RUN apt-get update && apt-get install -y \
    maven \
    mysql-client \
    iputils-ping \
    netcat-openbsd \
    && rm -rf /var/lib/apt/lists/*

# Créer l'utilisateur dev
RUN useradd -ms /bin/bash dev

USER dev
WORKDIR /workspace