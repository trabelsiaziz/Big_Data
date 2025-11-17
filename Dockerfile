FROM java:8u102-jre

ENV FLUME_VERSION=1.11.0
ENV FLUME_HOME=/opt/lib/flume


RUN apt-get update && \
    apt-get install -y ca-certificates && \
    update-ca-certificates

RUN mkdir -p /opt/lib && \
    wget -nv https://www.apache.org/dyn/closer.lua/flume/$FLUME_VERSION/apache-flume-$FLUME_VERSION-bin.tar.gz -O /opt/lib/apache-flume-$FLUME_VERSION-bin.tar.gz && \
    tar xzf /opt/lib/apache-flume-$FLUME_VERSION-bin.tar.gz -C /opt/lib && \
    mv /opt/lib/apache-flume-$FLUME_VERSION-bin /opt/lib/flume && \
    rm /opt/lib/apache-flume-$FLUME_VERSION-bin.tar.gz && \
    mv $FLUME_HOME/conf/flume-conf.properties.template $FLUME_HOME/conf/flume-conf.properties

VOLUME [ "/opt/lib/flume/conf" ]



