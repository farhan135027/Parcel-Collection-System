FROM ubuntu:22.04

RUN apt-get update && apt-get install -y --no-install-recommends \
    curl \
    ca-certificates \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /root

RUN mkdir -p /root/jdk /root/tomcat

RUN curl \
    -O https://download.oracle.com/java/21/latest/jdk-21_linux-x64_bin.tar.gz \
    -O https://dlcdn.apache.org/tomcat/tomcat-10/v10.1.55/bin/apache-tomcat-10.1.55.tar.gz

RUN tar -xzf /root/jdk-21_linux-x64_bin.tar.gz -C /root/jdk --strip-components=1 \
    && tar -xzf /root/apache-tomcat-10.1.55.tar.gz -C /root/tomcat --strip-components=1

RUN rm -rf /root/jdk-21_linux-x64_bin.tar.gz /root/apache-tomcat-10.1.55.tar.gz

ENV JAVA_HOME=/root/jdk
ENV CATALINA_HOME=/root/tomcat
ENV PATH=$CATALINA_HOME/bin:$JAVA_HOME/bin:$PATH

RUN rm -rf $CATALINA_HOME/webapps/ROOT

COPY . $CATALINA_HOME/webapps/ROOT

EXPOSE 8080

ENTRYPOINT ["catalina.sh", "run"]

# TODO: Set up JDBC and MySQL.