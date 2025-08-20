FROM python:3.10-bookworm

# Update and package installation
RUN apt-get update && \
    apt-get install -y --no-install-recommends \
        ca-certificates-java openjdk-17-jdk-headless p11-kit wkhtmltopdf libqt5gui5 \
    && apt-get clean && update-ca-certificates -f


# Get JADX Tool
ENV JADX_VERSION=1.4.7
RUN wget "https://github.com/skylot/jadx/releases/download/v$JADX_VERSION/jadx-$JADX_VERSION.zip" && \
    unzip "jadx-$JADX_VERSION.zip"

# Create user
ARG uid=1000
ARG gid=1000
ARG user=app
ARG group=app
RUN groupadd -g ${gid} ${group} \
    && useradd -u ${uid} -g ${group} -s /bin/sh ${user}

# Copy entrypoints
COPY entrypoint/web_entrypoint.sh entrypoint/worker_entrypoint.sh /
RUN chown ${uid}:${gid} /web_entrypoint.sh /worker_entrypoint.sh && \
    chmod u+x /web_entrypoint.sh /worker_entrypoint.sh

# Install build tools
RUN apt-get update && apt-get install -y --no-install-recommends \
    build-essential python3-dev pkg-config libpq-dev \
    && rm -rf /var/lib/apt/lists/*

# Upgrade pip & install dependencies first (better cache)
ENV PIP_DISABLE_PIP_VERSION_CHECK=1
RUN python -m pip install --upgrade "pip==24.2" "setuptools>=69,<70" "wheel>=0.42"

WORKDIR /app
COPY requirements.txt /app/requirements.txt
RUN pip install --no-cache-dir --use-pep517 -r requirements.txt

# Now copy application code
COPY . /app

# Encoding configuration
ENV LANG=en_US.UTF-8 \
    LANGUAGE=en_US:en \
    PYTHONIOENCODING=utf8

# Logs
RUN mkdir -p app/logs rabbitmq/logs && touch app/logs/debug.log

# Set permissions to the user
RUN chown -R ${uid}:${gid} /app

# Run as non-root
USER ${uid}

# Expose port
EXPOSE 8000
