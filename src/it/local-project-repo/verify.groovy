File file = new File(basedir, "build.log")
assert file.exists()

String text = file.getText("utf-8")

assert text.contains('[INFO] Rule 0: org.codehaus.mojo.extraenforcer.dependencies.BanDuplicateClasses passed')
assert text =~ /\[DEBUG\] Searching for duplicate classes in .*dumy-local-repo-1\.0\.pom/

return true
