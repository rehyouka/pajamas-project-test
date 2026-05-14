# Installation

```powershell
Windows PowerShell
版权所有（C） Microsoft Corporation。保留所有权利。

安装最新的 PowerShell，了解新功能和改进！https://aka.ms/PSWindows

# package
PS D:\Projects\pajamas-project-test> mvn clean package -DskipTests
[INFO] Scanning for projects...
[INFO] 
[INFO] --------------< io.github.rehyouka:pajamas-project-test >---------------
[INFO] Building pajamas-project-test 2025
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- clean:3.3.2:clean (default-clean) @ pajamas-project-test ---
[INFO] Deleting D:\Projects\pajamas-project-test\target
[INFO] 
[INFO] --- resources:3.3.1:resources (default-resources) @ pajamas-project-test ---
[INFO] Copying 1 resource from src\main\resources to target\classes
[INFO] Copying 3 resources from src\main\resources to target\classes
[INFO]
[INFO] --- compiler:3.13.0:compile (default-compile) @ pajamas-project-test ---
[INFO] Recompiling the module because of changed source code.
[INFO] Compiling 17 source files with javac [debug parameters release 17] to target\classes
[INFO] 
[INFO] --- resources:3.3.1:testResources (default-testResources) @ pajamas-project-test ---
[INFO] Copying 2 resources from src\test\resources to target\test-classes
[INFO]
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ pajamas-project-test ---
[INFO] Recompiling the module because of changed dependency.
[INFO] Compiling 27 source files with javac [debug parameters release 17] to target\test-classes
[INFO] 
[INFO] --- surefire:3.2.5:test (default-test) @ pajamas-project-test ---
[INFO] Tests are skipped.
[INFO]
[INFO] --- jar:3.4.2:jar (default-jar) @ pajamas-project-test ---
[INFO] Building jar: D:\Projects\pajamas-project-test\target\pajamas-project-test.jar
[INFO] 
[INFO] --- spring-boot:3.3.10:repackage (repackage) @ pajamas-project-test ---
[INFO] Replacing main artifact D:\Projects\pajamas-project-test\target\pajamas-project-test.jar with repackaged archive, adding nested dependencies in BOOT-INF/.
[INFO] The original artifact has been renamed to D:\Projects\pajamas-project-test\target\pajamas-project-test.jar.original
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  8.940 s
[INFO] Finished at: 2026-05-14T21:20:37+08:00
[INFO] ------------------------------------------------------------------------

# image building
PS D:\Projects\pajamas-project-test> docker build -t localhost:5000/pajamas-project-test-app:dev .
[+] Building 3.6s (8/8) FINISHED                                                                                                                                                                               docker:desktop-linux
 => [internal] load build definition from Dockerfile                                                                                                                                                                           0.0s
 => => transferring dockerfile: 188B                                                                                                                                                                                           0.0s 
 => [internal] load metadata for docker.io/library/eclipse-temurin:21-jre                                                                                                                                                      0.0s 
 => [internal] load .dockerignore                                                                                                                                                                                              0.0s 
 => => transferring context: 2B                                                                                                                                                                                                0.0s 
 => [1/3] FROM docker.io/library/eclipse-temurin:21-jre                                                                                                                                                                        0.0s 
 => [internal] load build context                                                                                                                                                                                              3.1s 
 => => transferring context: 115.19MB                                                                                                                                                                                          3.1s 
 => CACHED [2/3] WORKDIR /app                                                                                                                                                                                                  0.0s
 => [3/3] COPY target/pajamas-project-test.jar app.jar                                                                                                                                                                         0.3s 
 => exporting to image                                                                                                                                                                                                         0.2s
 => => exporting layers                                                                                                                                                                                                        0.1s 
 => => writing image sha256:55eb9ef68e601f80b7641105b7b7afc7e2af09196e237694c02fcf20936377bd                                                                                                                                   0.0s
 => => naming to localhost:5000/pajamas-project-test-app:dev                                                                                                                                                                   0.0s 

View build details: docker-desktop://dashboard/build/desktop-linux/desktop-linux/mdkhg7uw5cy1qd9bzq70trsd0

# push image to registry
PS D:\Projects\pajamas-project-test> docker push localhost:5000/pajamas-project-test-app:dev
The push refers to repository [localhost:5000/pajamas-project-test-app]
4820aa674e3d: Pushed
ac4434d4a644: Layer already exists
2a18b0422d48: Layer already exists
429aafc07cb6: Layer already exists
f755ac46bf52: Layer already exists
9d7c27b893d8: Layer already exists
a8346d259389: Layer already exists
dev: digest: sha256:ec5bfa229151fb5ad5a1df94b9bee9f9dd021adf434eebbde207cbc02d83db27 size: 1787

# deployment
PS D:\Projects\pajamas-project-test> helm upgrade --install pajamas-project-test .\helm\pajamas-project-test --namespace pajamas-project-test-dev --create-namespace --values .\helm\pajamas-project-test\values-dev.yaml --wait --timeout 5m
Release "pajamas-project-test" has been upgraded. Happy Helming!
NAME: pajamas-project-test
LAST DEPLOYED: Thu May 14 21:21:13 2026
NAMESPACE: pajamas-project-test-dev
STATUS: deployed
REVISION: 14
TEST SUITE: None
```

# Validation

```powershell
# pods
PS D:\Projects\pajamas-project-test> kubectl get pods -n pajamas-project-test-dev -w
NAME                                                  READY   STATUS    RESTARTS      AGE
deployment-pajamas-project-test-app-5c48db577-54pkg   1/1     Running   0             39s
pajamas-project-test-a-redis-master-0                 1/1     Running   4 (21h ago)   7d

# service
PS D:\Projects\pajamas-project-test> kubectl get svc -n pajamas-project-test-dev
NAME                                    TYPE        CLUSTER-IP       EXTERNAL-IP   PORT(S)     AGE
pajamas-project-test-a-redis-headless   ClusterIP   None             <none>        16379/TCP   7d
pajamas-project-test-a-redis-master     ClusterIP   10.97.17.176     <none>        16379/TCP   7d
pajamas-project-test-svc                ClusterIP   10.108.171.249   <none>        80/TCP      7d

# ingress
PS D:\Projects\pajamas-project-test> kubectl get ingress -n pajamas-project-test-dev
NAME                           CLASS   HOSTS          ADDRESS     PORTS   AGE
pajamas-project-test-ingress   nginx   pajamas.test   localhost   80      7d
```

# Restart

```shell
kubectl rollout restart deployment/deployment-pajamas-project-test-app -n pajamas-project-test-dev
```

# Uninstallation

```shell
# kubectl delete namespace pajamas-project-test-dev
helm uninstall pajamas-project-test -n pajamas-project-test-dev
```