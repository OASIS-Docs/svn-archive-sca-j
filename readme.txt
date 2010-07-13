<!--
 *
 * Copyright(C) OASIS(R) 2009,2010. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
-->

This Release directory contains the built form of the APIs and Annotations for SCA-J, as a JAR file.

The contents of this directory have been created using the command

	mvn deploy

from the root of the API_and_Annotation directory.

This command takes the JAR file built from that directory's contents and places it into a structure 
which matches the requirement for a Maven repository, along with related pom, md5 and sha1 files to 
verify the method of generation and the authenticity of the JAR file.

As an example for the V1.1, CD04 version of the specification, the JAR and its related files are placed
into the directory 

	\Release\org\oasis-open\sca\j\sca-caa-apis\1.1-CD04

This release directory can then be uploaded to a location on the Web which can serve as a Maven repository 
from which build systems can retrieve the JAR on demand.



Mike Edwards, 13/07/2010