<!--
Licensed to the Apache Software Foundation (ASF) under one
or more contributor license agreements.  See the NOTICE file
distributed with this work for additional information
regarding copyright ownership.  The ASF licenses this file
to you under the Apache License, Version 2.0 (the
"License"); you may not use this file except in compliance
with the License.  You may obtain a copy of the License at

http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing,
software distributed under the License is distributed on an
"AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
KIND, either express or implied.  See the License for the
specific language governing permissions and limitations
under the License.
-->

# Enforce Bytecode Version

This rule was removed in Extra Enforcer Rules 1.15.0. The Maven Enforcer Plugin has its own
[enforceBytecodeVersion](https://maven.apache.org/enforcer/enforcer-rules/enforceBytecodeVersion.html) rule since
version 3.6.3.

To migrate, use maven-enforcer-plugin 3.8.0 or later. Version 3.7.0 fixes `excludes`, and version 3.8.0 also checks the
classes directories of other modules in the reactor, such as `target/classes`. With a version before 3.6.3, a build that
configures `enforceBytecodeVersion` fails because the rule does not exist.

A configuration with only `maxJdkVersion`, such as `8` or `17`, works unchanged. Check these parameters, which the
built-in rule handles differently:

* **maxJdkVersion** - versions from 10 on have no `1.` prefix: use `11` instead of `1.11`.

* **includes** - only makes exceptions to `excludes`; on its own it does not limit the check to the listed artifacts. To
  check only some artifacts, exclude `*` and include those.

* **includes**, **excludes** - the pattern is `groupId:artifactId:version:type`, not `groupId:artifactId:type:version`, and
  a segment cannot be empty: use `*` instead.

* **resolutionScope** - does not exist. Instead of `runtime`, set `ignoredScopes` to `test` and `provided`. This also
  replaces `compile`, but transitive runtime dependencies are then checked too. Do not use `scopes` for this: a `test`
  dependency can then hide the version of the same artifact that is used at run time.

* **ignoredScopes**, **ignoreOptionals** - apply to the direct dependencies of the project, before transitive dependencies
  are resolved. Version 3.8.0 ignores both when `searchTransitive` is `false`.

* **processOncePerSession** - new, and `true` by default: an artifact is checked once per build, so only the first module
  that uses it reports a problem.

If you use none of the [other rules](./index.html), remove the `extra-enforcer-rules` dependency from the plugin.

Trademarks
----------

Apache, Apache Maven, Maven and the Apache feather logo are trademarks of The Apache Software Foundation.
