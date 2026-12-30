# rimfrost-framework-bff changelog

Changelog of rimfrost-framework-bff.

## 0.1.0 (2026-12-29)

### Features

-  lägg till dep-check workflow för interna beroenden ([f17e7](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/f17e7c7441719e5) Ulf Slunga)  

### Dependency updates

- update forsakringskassan/.github digest to 28e041c ([c8da0](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/c8da0ab24dfd495) renovate[bot])  
## 0.0.5 (2026-12-18)

### Bug Fixes

-  spotless ([09dc7](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/09dc77aef014663) Nils Elveros)  
-  take uuid instead of string ([2c38e](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/2c38e016f7fe9f3) Nils Elveros)  
-  move InformationsaccessPublicer etc to framework ([6243b](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/6243b9965b0df64) Nils Elveros)  

### Dependency updates

- update forsakringskassan/.github digest to 1c8b290 ([f9fac](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/f9face36e47f561) renovate[bot])  
## rimfrost-1_3 (2026-11-09)

## 0.0.4 (2026-11-07)

### Bug Fixes

-  vänta på Kafka-kvittens med timeout vid publicering av ILogg-event (FKPOC-1320) ([d8135](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/d8135e6fac64afa) julolsso)  

### Dependency updates

- update forsakringskassan/.github digest to cbc0db8 ([dfaed](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/dfaed089c8275aa) renovate[bot])  
### Other changes

**Update README.md**

* Co-authored-by: larpersso &lt;254442132+larpersso@users.noreply.github.com&gt; 

[8bf1f](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/8bf1fd5d9100163) Julia Olsson Ductus *2026-11-05 12:05:46*

**Merge main och placera FBFF-FR-06 efter FBFF-FR-05 (FKPOC-1102)**

* Co-Authored-By: Claude Opus 5.5 &lt;noreply@anthropic.com&gt; 

[fc86b](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/fc86b5dd04e12ec) julolsso *2026-11-04 14:22:30*


## 0.0.3 (2026-11-03)

### Bug Fixes

-  Add ILogg kafka client ([c0a80](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/c0a803be44c566e) Lars Persson)  

## 0.0.2 (2026-10-27)

### Bug Fixes

-  use shared bundle-maven-lib workflow references ([f5327](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/f5327b919b59026) Ulf Slunga)  

### Dependency updates

- update forsakringskassan/.github digest to cbd74f1 ([4e15d](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/4e15d8fa56e5f98) renovate[bot])  
- update dependency org.apache.maven.plugins:maven-compiler-plugin to v3.16.0 ([b277c](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/b277c5734846923) renovate[bot])  
- pin forsakringskassan/.github action to bfb01f7 ([a3794](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/a379470c0afb909) renovate[bot])  
## rimfrost-1_2 (2026-09-23)

## 0.0.1 (2026-09-23)

### Features

-  publicera test-jar med återanvändbara WireMock-hjälpklasser (FKPOC-1071) ([3e1d9](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/3e1d930eb5993b7) LisaWedin_Ductus)  
-  lägg till try-with-resources-hjälpklass för MDC-loggkontext (FKPOC-1070) ([bb0db](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/bb0db5703227fdd) LisaWedin_Ductus)  
-  vidarebefordra Authorization-header automatiskt till utgående anrop (FKPOC-1069) ([d1291](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/d1291970e558bab) LisaWedin_Ductus)  
-  generalisera hälsokontroll mot bakomliggande tjänst (FKPOC-1068) ([aa7ac](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/aa7aced4eeaf156) LisaWedin_Ductus)  
-  identifiera maskerat nätverksfel i exception-grafen (FKPOC-1067) ([f9458](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/f94582ada6520bc) LisaWedin_Ductus)  
-  hantera nätverksfel mot bakomliggande tjänst (FKPOC-1066) ([f528d](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/f528de84179bc76) LisaWedin_Ductus)  
-  lägg till global exception mapper för uppströmsfel och oväntade fel (FKPOC-1065) ([3fefd](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/3fefd0d0a2b6b33) LisaWedin_Ductus)  
-  lägg till typad ErrorResponse-record (FKPOC-1064) ([db159](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/db159a63976f1d1) LisaWedin_Ductus)  
-  koppla in återanvändbara CI/release-workflows ([4fce7](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/4fce795478dccd8) LisaWedin_Ductus)  
-  add repo grundstruktur for rimfrost-framework-bff ([3dfeb](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/3dfeb7e3ad36cd3) LisaWedin_Ductus)  

### Bug Fixes

-  nyckla WireMock-servrar per subklass och mjuka upp överdriven kommentar (FKPOC-1071) ([74624](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/7462420db3c7df9) LisaWedin_Ductus)  
-  applies spotless ([01d58](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/01d584a27e65021) LisaWedin_Ductus)  
-  LogContext.close() återställer föregående MDC-värde istället för att alltid ta bort nyckeln ([78550](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/78550c9a3645b19) LisaWedin_Ductus)  
-  byt ut deprecated new URL(String) mot URI.create(...).toURL() i UpstreamHealthCheck ([de3eb](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/de3eb85552f1dbe) LisaWedin_Ductus)  
-  skydda mot att en redan satt Authorization-header skrivs över och logga vid inaktivt request scope ([aa679](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/aa67908d430f872) LisaWedin_Ductus)  
-  lägg till beans.xml så GlobalExceptionMapper indexeras av konsumenter ([33bc5](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/33bc5673d3ff262) LisaWedin_Ductus)  
-  applies spotless ([42dab](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/42dab4dbdb7369c) LisaWedin_Ductus)  
-  lägg till maven wrapper (mvnw) ([980ac](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/980ac736f60598b) LisaWedin_Ductus)  
-  adds ticket file to gitignore ([da46d](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/da46dacafe9658f) LisaWedin_Ductus)  

### Other changes

**Update .mvn/wrapper/maven-wrapper.properties**

* Co-authored-by: larpersso &lt;254442132+larpersso@users.noreply.github.com&gt; 

[e0355](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/e03555a5f4e9be5) LisaWedin-Ductus *2026-09-21 11:43:47*

**Initial commit**


[eca09](https://github.com/Forsakringskassan/rimfrost-framework-bff/commit/eca09ba2ce470e1) LisaWedin_Ductus *2026-09-21 06:32:11*


