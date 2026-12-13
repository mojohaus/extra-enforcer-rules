File file = new File(basedir, "build.log")
assert file.exists()

String text = file.getText("utf-8")

assert text.contains('Rule 0: org.codehaus.mojo.extraenforcer.dependencies.EnforceBytecodeVersion failed with message:')
assert text.contains('Found Banned Dependency: localhost:log4j-api:jar:2.17.2')

return true
