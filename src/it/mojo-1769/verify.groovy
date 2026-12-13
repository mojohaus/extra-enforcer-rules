def log = new File(basedir, 'build.log').text
assert log.contains('BanDuplicateClasses failed with message:')
assert log.contains('commons-logging:commons-logging:jar:1.1.1:compile')
assert log.contains('org.slf4j:jcl-over-slf4j:jar:1.6.1:compile')
