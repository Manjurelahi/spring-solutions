#!/bin/sh
set -eu

printf '%s\n' 'Prerequisite completed before Tomcat started.' > /tmp/pre-deploy-marker
echo 'Prerequisite process completed; starting Tomcat.'
