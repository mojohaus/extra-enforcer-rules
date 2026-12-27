String text = new File(basedir, 'build.log').getText('UTF-8')

assert text.contains('Rule 0: org.codehaus.mojo.extraenforcer.dependencies.BanDuplicateClasses passed')
assert text.contains('Rule 1: org.apache.maven.enforcer.rules.dependency.EnforceBytecodeVersion failed')
assert text.contains('Found Banned Dependency: localhost:log4j-api:jar:2.17.2')
assert !text.contains('Rule name enforceBytecodeVersion is ambiguous')
