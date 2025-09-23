
# Compatibility Report

![semver MINOR](https://img.shields.io/badge/semver-MINOR-orange?logo=semver "semver MINOR")

## Summary

> [!WARNING]
>
> Compatible changes found while checking backward compatibility of version `7.17.0` with the previous version `7.16.0`.

<details markdown="1">
<summary>Expand to see options used.</summary>

- **Report only summary**: No
- **Report only changes**: Yes
- **Report only binary-incompatible changes**: No
- **Access modifier filter**: `PROTECTED`
- **Old archives**:
  - ![pmd-apex 7.16.0](https://img.shields.io/badge/pmd_apex-7.16.0-blue "pmd-apex 7.16.0")
- **New archives**:
  - ![pmd-apex 7.17.0](https://img.shields.io/badge/pmd_apex-7.17.0-blue "pmd-apex 7.17.0")
- **Evaluate annotations**: Yes
- **Include synthetic classes and class members**: No
- **Include specific elements**: No
- **Exclude specific elements**: Yes
  - `@net.sourceforge.pmd.annotation.Experimental`
  - `@net.sourceforge.pmd.annotation.InternalApi`
  - `net.sourceforge.pmd.lang.apex.internal`
  - `net.sourceforge.pmd.lang.apex.metrics.internal`
  - `net.sourceforge.pmd.lang.apex.rule.internal`
- **Ignore all missing classes**: No
- **Ignore specific missing classes**: No
- **Treat changes as errors**:
  - Any changes: No
  - Binary incompatible changes: No
  - Source incompatible changes: No
  - Incompatible changes caused by excluded classes: Yes
  - Semantically incompatible changes: No
  - Semantically incompatible changes, including development versions: No
- **Classpath mode**: `ONE_COMMON_CLASSPATH`
- **Old classpath**:
```

```
- **New classpath**:
```

```

</details>


## Results

| Status | Type                                                            | Serialization       | Compatibility Changes |
|--------|-----------------------------------------------------------------|---------------------|-----------------------|
| Added  | [net.sourceforge.pmd.lang.apex.rule.codestyle.AnnotationsNamingConventionsRule] | ![Not serializable] | ![Interface added] ![Method added to public class] |
| Added  | [net.sourceforge.pmd.lang.apex.rule.security.ApexCommandScheduleInjectionRule] | ![Not serializable] | ![Interface added] ![Method added to public class] |
| Added  | [net.sourceforge.pmd.lang.apex.rule.security.ApexDeprecatedApisRule] | ![Not serializable] | ![Interface added] ![Method added to public class] |
| Added  | [net.sourceforge.pmd.lang.apex.rule.security.ApexEnhancedCRUDChecksRule] | ![Not serializable] | ![Interface added] ![Method added to public class] |
| Added  | [net.sourceforge.pmd.lang.apex.rule.security.ApexInsecureDeserializationRule] | ![Not serializable] | ![Interface added] ![Method added to public class] |
| Added  | [net.sourceforge.pmd.lang.apex.rule.security.ApexSSRFRiskRule]  | ![Not serializable] | ![Interface added] ![Method added to public class] |
| Added  | [net.sourceforge.pmd.lang.apex.rule.security.ApexSensitiveLoggingRule] | ![Not serializable] | ![Interface added] ![Method added to public class] |
| Added  | [net.sourceforge.pmd.lang.apex.rule.security.ApexTaintSoqlRule] | ![Not serializable] | ![Interface added] ![Method added to public class] |
| Added  | [net.sourceforge.pmd.lang.apex.rule.security.ApexWeakAuthAndSharingRule] | ![Not serializable] | ![Interface added] ![Method added to public class] |
| Added  | [net.sourceforge.pmd.lang.apex.rule.security.HardcodedSecretsAndNamedCredentialsRule] | ![Not serializable] | ![Interface added] ![Method added to public class] |

<details markdown="1">
<summary>Expand for details.</summary>

___

<a id="user-content-net.sourceforge.pmd.lang.apex.rule.codestyle.annotationsnamingconventionsrule"></a>
### `net.sourceforge.pmd.lang.apex.rule.codestyle.AnnotationsNamingConventionsRule`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers    | Type      | Name                                   | Extends                  | JDK       | Serialization       | Compatibility Changes |
|--------|--------------|-----------|----------------------------------------|--------------------------|-----------|---------------------|-----------------------|
| Added  | **`public`** | **Class** | **`AnnotationsNamingConventionsRule`** | **[`AbstractApexRule`]** | **JDK 8** | ![Not serializable] | ![Interface added]    |


#### Implemented Interfaces

| Status | Interface                 | Compatibility Changes |
|--------|---------------------------|-----------------------|
| Added  | **[`ApexVisitor<P, R>`]** | ![No changes]         |
| Added  | **[`AstVisitor<P, R>`]**  | ![No changes]         |
| Added  | **[`Rule`]**              | ![No changes]         |
| Added  | **[`PropertySource`]**    | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor                              | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|------------------------------------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`AnnotationsNamingConventionsRule`**() |             |        | ![No changes]         |


#### Methods

| Status | Modifiers       | Generics | Type                       | Method                                     | Annotations | Throws | Compatibility Changes |
|--------|-----------------|----------|----------------------------|--------------------------------------------|-------------|--------|-----------------------|
| Added  | **`protected`** |          | **[`RuleTargetSelector`]** | **`buildTargetSelector`**()                |             |        | ![No changes]         |
| Added  | **`public`**    |          | **[`Object`]**             | **`visit`**([`ASTAnnotation`], [`Object`]) |             |        | ![Method added to public class] |

___

<a id="user-content-net.sourceforge.pmd.lang.apex.rule.security.apexcommandscheduleinjectionrule"></a>
### `net.sourceforge.pmd.lang.apex.rule.security.ApexCommandScheduleInjectionRule`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers    | Type      | Name                                   | Extends                  | JDK       | Serialization       | Compatibility Changes |
|--------|--------------|-----------|----------------------------------------|--------------------------|-----------|---------------------|-----------------------|
| Added  | **`public`** | **Class** | **`ApexCommandScheduleInjectionRule`** | **[`AbstractApexRule`]** | **JDK 8** | ![Not serializable] | ![Interface added]    |


#### Implemented Interfaces

| Status | Interface                 | Compatibility Changes |
|--------|---------------------------|-----------------------|
| Added  | **[`ApexVisitor<P, R>`]** | ![No changes]         |
| Added  | **[`AstVisitor<P, R>`]**  | ![No changes]         |
| Added  | **[`Rule`]**              | ![No changes]         |
| Added  | **[`PropertySource`]**    | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor                              | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|------------------------------------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`ApexCommandScheduleInjectionRule`**() |             |        | ![No changes]         |


#### Methods

| Status | Modifiers    | Generics | Type           | Method                                               | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|----------------|------------------------------------------------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **[`Object`]** | **`visit`**([`ASTVariableDeclaration`], [`Object`])  |             |        | ![Method added to public class] |
| Added  | **`public`** |          | **[`Object`]** | **`visit`**([`ASTAssignmentExpression`], [`Object`]) |             |        | ![Method added to public class] |
| Added  | **`public`** |          | **[`Object`]** | **`visit`**([`ASTFieldDeclaration`], [`Object`])     |             |        | ![Method added to public class] |
| Added  | **`public`** |          | **[`Object`]** | **`visit`**([`ASTMethodCallExpression`], [`Object`]) |             |        | ![Method added to public class] |

___

<a id="user-content-net.sourceforge.pmd.lang.apex.rule.security.apexdeprecatedapisrule"></a>
### `net.sourceforge.pmd.lang.apex.rule.security.ApexDeprecatedApisRule`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers    | Type      | Name                         | Extends                  | JDK       | Serialization       | Compatibility Changes |
|--------|--------------|-----------|------------------------------|--------------------------|-----------|---------------------|-----------------------|
| Added  | **`public`** | **Class** | **`ApexDeprecatedApisRule`** | **[`AbstractApexRule`]** | **JDK 8** | ![Not serializable] | ![Interface added]    |


#### Implemented Interfaces

| Status | Interface                 | Compatibility Changes |
|--------|---------------------------|-----------------------|
| Added  | **[`ApexVisitor<P, R>`]** | ![No changes]         |
| Added  | **[`AstVisitor<P, R>`]**  | ![No changes]         |
| Added  | **[`Rule`]**              | ![No changes]         |
| Added  | **[`PropertySource`]**    | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor                    | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|--------------------------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`ApexDeprecatedApisRule`**() |             |        | ![No changes]         |


#### Methods

| Status | Modifiers       | Generics | Type                       | Method                                    | Annotations | Throws | Compatibility Changes |
|--------|-----------------|----------|----------------------------|-------------------------------------------|-------------|--------|-----------------------|
| Added  | **`protected`** |          | **[`RuleTargetSelector`]** | **`buildTargetSelector`**()               |             |        | ![No changes]         |
| Added  | **`public`**    |          | **[`Object`]**             | **`visit`**([`ASTUserClass`], [`Object`]) |             |        | ![Method added to public class] |

___

<a id="user-content-net.sourceforge.pmd.lang.apex.rule.security.apexenhancedcrudchecksrule"></a>
### `net.sourceforge.pmd.lang.apex.rule.security.ApexEnhancedCRUDChecksRule`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers    | Type      | Name                             | Extends                  | JDK       | Serialization       | Compatibility Changes |
|--------|--------------|-----------|----------------------------------|--------------------------|-----------|---------------------|-----------------------|
| Added  | **`public`** | **Class** | **`ApexEnhancedCRUDChecksRule`** | **[`AbstractApexRule`]** | **JDK 8** | ![Not serializable] | ![Interface added]    |


#### Implemented Interfaces

| Status | Interface                 | Compatibility Changes |
|--------|---------------------------|-----------------------|
| Added  | **[`ApexVisitor<P, R>`]** | ![No changes]         |
| Added  | **[`AstVisitor<P, R>`]**  | ![No changes]         |
| Added  | **[`Rule`]**              | ![No changes]         |
| Added  | **[`PropertySource`]**    | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor                        | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|------------------------------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`ApexEnhancedCRUDChecksRule`**() |             |        | ![No changes]         |


#### Methods

| Status | Modifiers       | Generics | Type                       | Method                                    | Annotations | Throws | Compatibility Changes |
|--------|-----------------|----------|----------------------------|-------------------------------------------|-------------|--------|-----------------------|
| Added  | **`protected`** |          | **[`RuleTargetSelector`]** | **`buildTargetSelector`**()               |             |        | ![No changes]         |
| Added  | **`public`**    |          | **[`Object`]**             | **`visit`**([`ASTUserClass`], [`Object`]) |             |        | ![Method added to public class] |

___

<a id="user-content-net.sourceforge.pmd.lang.apex.rule.security.apexinsecuredeserializationrule"></a>
### `net.sourceforge.pmd.lang.apex.rule.security.ApexInsecureDeserializationRule`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers    | Type      | Name                                  | Extends                  | JDK       | Serialization       | Compatibility Changes |
|--------|--------------|-----------|---------------------------------------|--------------------------|-----------|---------------------|-----------------------|
| Added  | **`public`** | **Class** | **`ApexInsecureDeserializationRule`** | **[`AbstractApexRule`]** | **JDK 8** | ![Not serializable] | ![Interface added]    |


#### Implemented Interfaces

| Status | Interface                 | Compatibility Changes |
|--------|---------------------------|-----------------------|
| Added  | **[`ApexVisitor<P, R>`]** | ![No changes]         |
| Added  | **[`AstVisitor<P, R>`]**  | ![No changes]         |
| Added  | **[`Rule`]**              | ![No changes]         |
| Added  | **[`PropertySource`]**    | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor                             | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|-----------------------------------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`ApexInsecureDeserializationRule`**() |             |        | ![No changes]         |


#### Methods

| Status | Modifiers    | Generics | Type           | Method                                               | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|----------------|------------------------------------------------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **[`Object`]** | **`visit`**([`ASTMethodCallExpression`], [`Object`]) |             |        | ![Method added to public class] |

___

<a id="user-content-net.sourceforge.pmd.lang.apex.rule.security.apexssrfriskrule"></a>
### `net.sourceforge.pmd.lang.apex.rule.security.ApexSSRFRiskRule`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers    | Type      | Name                   | Extends                  | JDK       | Serialization       | Compatibility Changes |
|--------|--------------|-----------|------------------------|--------------------------|-----------|---------------------|-----------------------|
| Added  | **`public`** | **Class** | **`ApexSSRFRiskRule`** | **[`AbstractApexRule`]** | **JDK 8** | ![Not serializable] | ![Interface added]    |


#### Implemented Interfaces

| Status | Interface                 | Compatibility Changes |
|--------|---------------------------|-----------------------|
| Added  | **[`ApexVisitor<P, R>`]** | ![No changes]         |
| Added  | **[`AstVisitor<P, R>`]**  | ![No changes]         |
| Added  | **[`Rule`]**              | ![No changes]         |
| Added  | **[`PropertySource`]**    | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor              | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|--------------------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`ApexSSRFRiskRule`**() |             |        | ![No changes]         |


#### Methods

| Status | Modifiers       | Generics | Type                       | Method                                    | Annotations | Throws | Compatibility Changes |
|--------|-----------------|----------|----------------------------|-------------------------------------------|-------------|--------|-----------------------|
| Added  | **`protected`** |          | **[`RuleTargetSelector`]** | **`buildTargetSelector`**()               |             |        | ![No changes]         |
| Added  | **`public`**    |          | **[`Object`]**             | **`visit`**([`ASTUserClass`], [`Object`]) |             |        | ![Method added to public class] |

___

<a id="user-content-net.sourceforge.pmd.lang.apex.rule.security.apexsensitiveloggingrule"></a>
### `net.sourceforge.pmd.lang.apex.rule.security.ApexSensitiveLoggingRule`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers    | Type      | Name                           | Extends                  | JDK       | Serialization       | Compatibility Changes |
|--------|--------------|-----------|--------------------------------|--------------------------|-----------|---------------------|-----------------------|
| Added  | **`public`** | **Class** | **`ApexSensitiveLoggingRule`** | **[`AbstractApexRule`]** | **JDK 8** | ![Not serializable] | ![Interface added]    |


#### Implemented Interfaces

| Status | Interface                 | Compatibility Changes |
|--------|---------------------------|-----------------------|
| Added  | **[`ApexVisitor<P, R>`]** | ![No changes]         |
| Added  | **[`AstVisitor<P, R>`]**  | ![No changes]         |
| Added  | **[`Rule`]**              | ![No changes]         |
| Added  | **[`PropertySource`]**    | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor                      | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|----------------------------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`ApexSensitiveLoggingRule`**() |             |        | ![No changes]         |


#### Methods

| Status | Modifiers       | Generics | Type                       | Method                                    | Annotations | Throws | Compatibility Changes |
|--------|-----------------|----------|----------------------------|-------------------------------------------|-------------|--------|-----------------------|
| Added  | **`protected`** |          | **[`RuleTargetSelector`]** | **`buildTargetSelector`**()               |             |        | ![No changes]         |
| Added  | **`public`**    |          | **[`Object`]**             | **`visit`**([`ASTUserClass`], [`Object`]) |             |        | ![Method added to public class] |

___

<a id="user-content-net.sourceforge.pmd.lang.apex.rule.security.apextaintsoqlrule"></a>
### `net.sourceforge.pmd.lang.apex.rule.security.ApexTaintSoqlRule`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers    | Type      | Name                    | Extends                  | JDK       | Serialization       | Compatibility Changes |
|--------|--------------|-----------|-------------------------|--------------------------|-----------|---------------------|-----------------------|
| Added  | **`public`** | **Class** | **`ApexTaintSoqlRule`** | **[`AbstractApexRule`]** | **JDK 8** | ![Not serializable] | ![Interface added]    |


#### Implemented Interfaces

| Status | Interface                 | Compatibility Changes |
|--------|---------------------------|-----------------------|
| Added  | **[`ApexVisitor<P, R>`]** | ![No changes]         |
| Added  | **[`AstVisitor<P, R>`]**  | ![No changes]         |
| Added  | **[`Rule`]**              | ![No changes]         |
| Added  | **[`PropertySource`]**    | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor               | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|---------------------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`ApexTaintSoqlRule`**() |             |        | ![No changes]         |


#### Methods

| Status | Modifiers       | Generics | Type                       | Method                                    | Annotations | Throws | Compatibility Changes |
|--------|-----------------|----------|----------------------------|-------------------------------------------|-------------|--------|-----------------------|
| Added  | **`protected`** |          | **[`RuleTargetSelector`]** | **`buildTargetSelector`**()               |             |        | ![No changes]         |
| Added  | **`public`**    |          | **[`Object`]**             | **`visit`**([`ASTUserClass`], [`Object`]) |             |        | ![Method added to public class] |

___

<a id="user-content-net.sourceforge.pmd.lang.apex.rule.security.apexweakauthandsharingrule"></a>
### `net.sourceforge.pmd.lang.apex.rule.security.ApexWeakAuthAndSharingRule`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers    | Type      | Name                             | Extends                  | JDK       | Serialization       | Compatibility Changes |
|--------|--------------|-----------|----------------------------------|--------------------------|-----------|---------------------|-----------------------|
| Added  | **`public`** | **Class** | **`ApexWeakAuthAndSharingRule`** | **[`AbstractApexRule`]** | **JDK 8** | ![Not serializable] | ![Interface added]    |


#### Implemented Interfaces

| Status | Interface                 | Compatibility Changes |
|--------|---------------------------|-----------------------|
| Added  | **[`ApexVisitor<P, R>`]** | ![No changes]         |
| Added  | **[`AstVisitor<P, R>`]**  | ![No changes]         |
| Added  | **[`Rule`]**              | ![No changes]         |
| Added  | **[`PropertySource`]**    | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor                        | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|------------------------------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`ApexWeakAuthAndSharingRule`**() |             |        | ![No changes]         |


#### Methods

| Status | Modifiers       | Generics | Type                       | Method                                    | Annotations | Throws | Compatibility Changes |
|--------|-----------------|----------|----------------------------|-------------------------------------------|-------------|--------|-----------------------|
| Added  | **`protected`** |          | **[`RuleTargetSelector`]** | **`buildTargetSelector`**()               |             |        | ![No changes]         |
| Added  | **`public`**    |          | **[`Object`]**             | **`visit`**([`ASTUserClass`], [`Object`]) |             |        | ![Method added to public class] |

___

<a id="user-content-net.sourceforge.pmd.lang.apex.rule.security.hardcodedsecretsandnamedcredentialsrule"></a>
### `net.sourceforge.pmd.lang.apex.rule.security.HardcodedSecretsAndNamedCredentialsRule`

- [X] Binary-compatible
- [X] Source-compatible
- [X] Serialization-compatible

| Status | Modifiers    | Type      | Name                                   | Extends                  | JDK       | Serialization       | Compatibility Changes |
|--------|--------------|-----------|----------------------------------------|--------------------------|-----------|---------------------|-----------------------|
| Added  | **`public`** | **Class** | **`HardcodedSecret…dCredentialsRule`** | **[`AbstractApexRule`]** | **JDK 8** | ![Not serializable] | ![Interface added]    |


#### Implemented Interfaces

| Status | Interface                 | Compatibility Changes |
|--------|---------------------------|-----------------------|
| Added  | **[`ApexVisitor<P, R>`]** | ![No changes]         |
| Added  | **[`AstVisitor<P, R>`]**  | ![No changes]         |
| Added  | **[`Rule`]**              | ![No changes]         |
| Added  | **[`PropertySource`]**    | ![No changes]         |


#### Constructors

| Status | Modifiers    | Generics | Constructor                                     | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|-------------------------------------------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **`HardcodedSecretsAndNamedCredentialsRule`**() |             |        | ![No changes]         |


#### Methods

| Status | Modifiers    | Generics | Type           | Method                                               | Annotations | Throws | Compatibility Changes |
|--------|--------------|----------|----------------|------------------------------------------------------|-------------|--------|-----------------------|
| Added  | **`public`** |          | **[`Object`]** | **`visit`**([`ASTLiteralExpression`], [`Object`])    |             |        | ![Method added to public class] |
| Added  | **`public`** |          | **[`Object`]** | **`visit`**([`ASTMethodCallExpression`], [`Object`]) |             |        | ![Method added to public class] |
| Added  | **`public`** |          | **[`Object`]** | **`visit`**([`ASTFieldDeclaration`], [`Object`])     |             |        | ![Method added to public class] |


</details>


___

*Generated on: 2025-09-23 17:25:43.380+0200*.

[Interface added]: https://img.shields.io/badge/Interface_added-orange "Interface added"
[Method added to public class]: https://img.shields.io/badge/Method_added_to_public_class-yellow "Method added to public class"
[No changes]: https://img.shields.io/badge/No_changes-green "No changes"
[Not serializable]: https://img.shields.io/badge/Not_serializable-green "Not serializable"
[`ASTAnnotation`]: # "net.sourceforge.pmd.lang.apex.ast.ASTAnnotation"
[`ASTAssignmentExpression`]: # "net.sourceforge.pmd.lang.apex.ast.ASTAssignmentExpression"
[`ASTFieldDeclaration`]: # "net.sourceforge.pmd.lang.apex.ast.ASTFieldDeclaration"
[`ASTLiteralExpression`]: # "net.sourceforge.pmd.lang.apex.ast.ASTLiteralExpression"
[`ASTMethodCallExpression`]: # "net.sourceforge.pmd.lang.apex.ast.ASTMethodCallExpression"
[`ASTUserClass`]: # "net.sourceforge.pmd.lang.apex.ast.ASTUserClass"
[`ASTVariableDeclaration`]: # "net.sourceforge.pmd.lang.apex.ast.ASTVariableDeclaration"
[`AbstractApexRule`]: # "net.sourceforge.pmd.lang.apex.rule.AbstractApexRule"
[`ApexVisitor<P, R>`]: # "net.sourceforge.pmd.lang.apex.ast.ApexVisitor<P extends java.lang.Object, R extends java.lang.Object>"
[`AstVisitor<P, R>`]: # "net.sourceforge.pmd.lang.ast.AstVisitor<P extends java.lang.Object, R extends java.lang.Object>"
[`Object`]: # "java.lang.Object"
[`PropertySource`]: # "net.sourceforge.pmd.properties.PropertySource"
[`RuleTargetSelector`]: # "net.sourceforge.pmd.lang.rule.RuleTargetSelector"
[`Rule`]: # "net.sourceforge.pmd.lang.rule.Rule"
[net.sourceforge.pmd.lang.apex.rule.codestyle.AnnotationsNamingConventionsRule]: #user-content-net.sourceforge.pmd.lang.apex.rule.codestyle.annotationsnamingconventionsrule
[net.sourceforge.pmd.lang.apex.rule.security.ApexCommandScheduleInjectionRule]: #user-content-net.sourceforge.pmd.lang.apex.rule.security.apexcommandscheduleinjectionrule
[net.sourceforge.pmd.lang.apex.rule.security.ApexDeprecatedApisRule]: #user-content-net.sourceforge.pmd.lang.apex.rule.security.apexdeprecatedapisrule
[net.sourceforge.pmd.lang.apex.rule.security.ApexEnhancedCRUDChecksRule]: #user-content-net.sourceforge.pmd.lang.apex.rule.security.apexenhancedcrudchecksrule
[net.sourceforge.pmd.lang.apex.rule.security.ApexInsecureDeserializationRule]: #user-content-net.sourceforge.pmd.lang.apex.rule.security.apexinsecuredeserializationrule
[net.sourceforge.pmd.lang.apex.rule.security.ApexSSRFRiskRule]: #user-content-net.sourceforge.pmd.lang.apex.rule.security.apexssrfriskrule
[net.sourceforge.pmd.lang.apex.rule.security.ApexSensitiveLoggingRule]: #user-content-net.sourceforge.pmd.lang.apex.rule.security.apexsensitiveloggingrule
[net.sourceforge.pmd.lang.apex.rule.security.ApexTaintSoqlRule]: #user-content-net.sourceforge.pmd.lang.apex.rule.security.apextaintsoqlrule
[net.sourceforge.pmd.lang.apex.rule.security.ApexWeakAuthAndSharingRule]: #user-content-net.sourceforge.pmd.lang.apex.rule.security.apexweakauthandsharingrule
[net.sourceforge.pmd.lang.apex.rule.security.HardcodedSecretsAndNamedCredentialsRule]: #user-content-net.sourceforge.pmd.lang.apex.rule.security.hardcodedsecretsandnamedcredentialsrule
