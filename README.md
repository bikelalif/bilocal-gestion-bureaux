Groupe:
- Nom1 Prenom1 (to be adapted)
- Nom2 Prenom2 (to be adapted)

Structure du projet:
$ tree
.
├── Code                 // le code du logiciel dans un module Maven

├── Modelisation         // le dossier de modélisation avec sources + PDF

├── Rapport              // le rapport qui contient tous les modèles et les tests

├── Suivi
    └── readme.md        // les messages échangés lors du suivi entre séances

└── README.md            // ce fichier

================================================================================

Software prerequisites:
-----------------------
	1. JAVA Version >= 11.0
	   (https://openjdk.java.net/install/index.html)
	2. Maven Version >= 3.8.7
	   (http://maven.apache.org/)

Shell variables to set in your ~/.bashrc file:
----------------------------------------------
	1. if JAVA is not installed from an archive file,
$
export JAVA_HOME=<the root directory of your Java installation>
export CLASSPATH=$JAVA_HOME/lib

Before using the Maven module:
------------------------------
Modify the line 
 <artifactId>GELO-Nom1prenom1-Nom2prenom2</artifactId>
in the file Code/pom.xml

Compilation and installation:
-----------------------------
	To compile and install the modules, execute the following command.
$
(cd Code; mvn install)
$
	Use the following options if you do not want to compile and execute
        the JUnit tests and do not want to generate the JavaDoc files.
        Then, the build process is much more rapid.
$
(cd Code; mvn install -Dmaven.test.skip=true -DskipTests -Dmaven.javadoc.skip=true -Dcheckstyle.skip)
$

In Eclipse:
-----------
	To load the project in Eclipse, either use the maven plugin (File >
	Import > Maven > Existing maven project), or create the Eclipse project
	using the following command and then create a Java project in Eclipse:
$
(cd Code; mvn eclipse:clean eclipse:eclipse)
$
