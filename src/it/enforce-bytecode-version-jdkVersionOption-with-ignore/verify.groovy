def log = new File(basedir, 'build.log').text
assert log.contains('Rule 0: org.codehaus.mojo.extraenforcer.dependencies.EnforceBytecodeVersion passed')
