#!/bin/sh
set -eu

/usr/local/bin/prepare-before-deploy.sh
exec /usr/local/tomcat/bin/catalina.sh run
