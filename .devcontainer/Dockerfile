FROM debian:trixie-slim

RUN apt-get update \
 && apt-get install -y --no-install-recommends \
      ca-certificates curl git less micro procps \
      python3 python3-venv python3-pip python3-pytest python3-tinydb pylint nodejs npm \
      default-jdk-headless \
 && npm install -g pyright@1.1.414 \
 && apt-get purge -y --auto-remove npm \
 && rm -rf /var/lib/apt/lists/*

RUN useradd --create-home --shell /bin/bash --uid 1000 comp303

USER comp303
ENV LANG="C.UTF-8"
ENV EDITOR="micro"
ENV PATH="/home/comp303/.local/bin:${PATH}"
COPY --chown=comp303:comp303 gradle-warmup /home/comp303/gradle-warmup
RUN cd ~/gradle-warmup \
 && sh gradlew --no-daemon build jacocoTestReport \
 && rm -rf ~/gradle-warmup
RUN mkdir -p ~/.config/git \
 && curl -fsSL https://claude.ai/install.sh | bash \
 && claude --version
