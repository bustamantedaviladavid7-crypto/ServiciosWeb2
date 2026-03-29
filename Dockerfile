FROM ubuntu:latest
LABEL authors="yenni"

ENTRYPOINT ["top", "-b"]