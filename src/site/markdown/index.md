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

# Extra Enforcer Rules

[Apache's Maven Enforcer Plugin](https://maven.apache.org/plugins/maven-enforcer-plugin/) is used to apply and
enforce rules on your Maven projects.

The Enforcer plugin ships with a set of [standard rules](https://maven.apache.org/enforcer/enforcer-rules/index.html)

The MojoHaus project hosts this project to provide extra rules which are not part of the standard rule set.

These extra rules are available for use with Apache's Maven Enforcer Plugin:

* [banDuplicateClasses](./banDuplicateClasses.html) - verifies that there are no duplicate classes in the dependencies.

* [requirePropertyDiverges](./requirePropertyDiverges.html) - verifies that a property in a child project diverges from one given in another project.

* [requireDeveloperRoles](./requireDeveloperRoles.html) - verifies that certain roles are represented by at least one developer.

* [requireContributorRoles](./requireContributorRoles.html) - verifies that certain roles are represented by at least one contributor.

* [enforceBytecodeVersion](./enforceBytecodeVersion.html) - verifies that there are no classes in dependencies having bytecode versions higher than specified.
  **Deprecated**, use the [rule of the Maven Enforcer Plugin](https://maven.apache.org/enforcer/enforcer-rules/enforceBytecodeVersion.html) instead.

* [banCircularDependencies](./banCircularDependencies.html) - verifies that there are no circular dependencies in the project.

* [requireEncoding](./requireEncoding.html) - verifies that source files have a required encoding.

* [requireProjectUrl](./requireProjectUrl.html) - verifies that the project defines a URL, optionally matching a regular expression.

* [requireManagedDeps](./requireManagedDeps.html) - verifies that dependencies are managed.

* [earModuleClasspath](./earModuleClasspath.html) - verifies that the Class-Path manifest entries of the modules in an EAR resolve to files in the EAR.

## Usage

Instructions on how to use the Extra Enforcer Rules can be found on the [usage page](./usage.html).

In case you still have questions regarding the plugin's usage, please feel free to contact the
[user mailing list](./mailing-lists.html). The posts to the mailing list are archived and could
already contain the answer to your question as part of an older thread. Hence, it is also worth browsing/searching
the [mail archive](./mailing-lists.html).

If you feel like the plugin is missing a feature or has a defect, you can fill a feature request or bug report in our
[issue tracker](./issue-management.html). When creating a new issue, please provide a comprehensive description of your
concern. Especially for fixing bugs it is crucial that the developers can reproduce your problem. For this reason,
entire debug logs, POMs or most preferably little demo projects attached to the issue are very much appreciated.
Of course, patches are welcome, too. Contributors can check out the project from our
[source repository](./scm.html) and will find supplementary information in the
[guide to submitting a patch](https://www.mojohaus.org/contribution/submitting-a-patch.html).

## Trademarks

Apache, Apache Maven, Maven and the Apache feather logo are trademarks of The Apache Software Foundation.
