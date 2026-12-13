File file = new File(basedir, "build.log")
assert file.exists()

String text = file.getText("utf-8")

assert text.contains('Rule 0: org.codehaus.mojo.extraenforcer.dependencies.BanDuplicateClasses failed with message:')
assert text.contains('Duplicate class found:')
assert text.contains('commons-logging:commons-logging:jar:1.2:compile')
assert text.contains('org.slf4j:jcl-over-slf4j:jar:1.7.25:compile')
assert text.contains('org/apache/commons/logging/impl/NoOpLog.class')

return true
