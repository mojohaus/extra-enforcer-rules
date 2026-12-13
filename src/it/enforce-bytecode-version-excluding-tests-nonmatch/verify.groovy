def log = new File(basedir, 'build.log').text
assert log.contains('EnforceBytecodeVersion failed with message:')
assert log.contains('Found Banned Dependency: junit:junit:jar:4.13.2')
