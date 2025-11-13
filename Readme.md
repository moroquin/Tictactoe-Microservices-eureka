
```bash
curl https://start.spring.io/starter.tgz -d dependencies=eureka-server -d name=eureka-server -d groupId=com.ddd.tictactoe.services -d artifactId=eureka-serve -d javaVersion=21 -d bootVersion=3.4.0 | tar -xzvf -
curl https://start.spring.io/starter.tgz -d dependencies=config-server -d name=config-server -d groupId=com.ddd.tictactoe.services -d artifactId=config-server -d javaVersion=21 -d bootVersion=3.4.0 | tar -xzvf -
curl https://start.spring.io/starter.tgz -d dependencies=api-gateway -d name=api-gateway -d groupId=com.ddd.tictactoe.services -d artifactId=api-gateway -d javaVersion=21 -d bootVersion=3.4.0 | tar -xzvf -
```

```bash
spring init --boot-version=3.4.0 --java-version=21 --dependencies=cloud-config-server,actuator --name=config-server --package-name=com.ddd.tictactoe.services --build=maven config-server
spring init --boot-version=3.4.0 --java-version=21 --dependencies=cloud-eureka-server,actuator --name=eureka-server --package-name=com.ddd.tictactoe.services --build=maven eureka-server
spring init --boot-version=3.4.0 --java-version=21 --dependencies=cloud-gateway,actuator --name=api-gateway --package-name=com.ddd.tictactoe.services --build=maven api-gateway

```

```bash
spring init --boot-version=3.4.0 --java-version=21 --dependencies=web,actuator,cloud-eureka --name=ttt-game --package-name=com.ddd.tictactoe.game --build=maven game
spring init --boot-version=3.4.0 --java-version=21 --dependencies=web,actuator --name=board --package-name=com.ddd.tictactoe.board --build=maven board

```
