# Getting Started

### Reference Documentation
For further reference, please consider the following sections:

* [Official Gradle documentation](https://docs.gradle.org)
* [Spring Boot Gradle Plugin Reference Guide](https://docs.spring.io/spring-boot/4.0.2/gradle-plugin)
* [Create an OCI image](https://docs.spring.io/spring-boot/4.0.2/gradle-plugin/packaging-oci-image.html)

### Additional Links
These additional references should also help you:

## Install K3s

curl -sfL https://get.k3s.io | sh -


### Build docker Image

./gradlew bootBuildImage

or

docker build -t kubernetes-api:latest .
docker save kubernetes-api:latest -o kubernetes-api.tar
docker load -i kubernetes-api.tar

## Deploy

Running war application

java -jar build/libs/User-0.0.1-SNAPSHOT.war
kubectl apply -f deployment.yaml

* [Gradle Build Scans – insights for your project's build](https://scans.gradle.com#gradle)

