# RunnableJarExample

#Bu oddiy Java dastur bo'lib, IntelliJ IDEA yoki terminal orqali runnable JAR yaratish mumkin.

## IntelliJ IDEA orqali JAR qilish:
1. File -> Project Structure -> Artifacts -> "+" -> JAR -> From modules with dependencies tanla.
2. Main klassni tanla.
3. Build -> Build Artifacts -> Build.
4. JAR fayl "out/artifacts/..." ichida bo'ladi.

## Terminal orqali (javac + jar):
1. cd src
2. javac Main.java
3. jar cfe Main.jar Main Main.class
4. java -jar Main.jar
