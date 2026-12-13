def log = new File(basedir, 'build.log').text
assert log.contains('BanDuplicateClasses failed with message:')
assert log.contains('org.apache.tomcat:tomcat-servlet-api:jar:')
assert log.contains('org.jboss.spec.javax.servlet:jboss-servlet-api_3.0_spec:jar:1.0.2.Final:compile')
