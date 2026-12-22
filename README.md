[English](README.md) | [Русский](README.ru.md)

# Java Maven Archetypes

A collection of Maven archetypes for a quick start on Java projects.

* **Group ID (local):** `io.github.tofa2021`
* **Group ID (JitPack):** `com.github.Tofa2021.MavenArchetypes`

---

## Available Archetypes

### 1. Quick Archetype (`quick-archetype`)
A minimalist template for a pure Java project.
* **Structure:** basic `Main.java` class, configured `pom.xml`, and `.gitignore`.

### 2. Base Archetype (`base-archetype`)
A standard base template for a pure Java project with resource and test support.
* **Structure:** `Main.java`, `application.properties`, basic `MainTest.java` test, `pom.xml`, and `.gitignore`.

### 3. Console Menu Archetype (`console-menu-archetype`)
A template for console applications with a ready-to-use interactive menu skeleton.
* **Structure:**
  * `core` — core business logic.
  * `ui.config` — factory, adapter, and console menu configuration (`ConsoleMenu`, `ConsoleMenuFactory`, `ConsoleMenuAdapter`).
  * `ui.action` — user actions.
  * `Main.java` and basic `MainTest.java` test.

### 4. Hexagonal Archetype (`hexagonal-archetype`)
A pure Java project template organized according to hexagonal architecture principles.
* **Structure:**
  * `domain` (`model`, `exception`) — core business logic and domain models.
  * `application` (`service`, `port`) — use cases and port interfaces.
  * `infrastructure` (`web`, `persistence`) — external adapters.

### 5. Spring Layered Archetype (`spring-layered-archetype`)
Classic layered architecture for Spring Boot projects.
* **Structure:**
  * `config` — Spring configurations.
  * `controller` — REST controllers.
  * `service` — business logic layer.
  * `repository` — data access layer.
  * `model` — entities.
  * `exception` — exception handling.

### 6. Spring Hexagonal Archetype (`spring-hexagonal-archetype`)
Hexagonal architecture adapted for the Spring Boot ecosystem.
* **Structure:**
  * `domain` (`model`, `exception`) — independent domain core.
  * `application` (`service`, `port`) — application services and ports.
  * `infrastructure` (`config`, `web/dto`, `persistence/model`, `persistence/repository`) — Spring components, controllers, DTOs, JPA entities, and repositories.

---

## Creating a Project from an Archetype Without Installation (via JitPack)
You need to include JitPack in your Maven settings (`~/.m2/settings.xml`).
1. Create a profile.
2. Add repository with id `archetype` and address `https://jitpack.io`.
3. Activate the profile in the active profiles block.

### Option A. Via Console
Run in your terminal (inside the folder where the project should be created):

```bash
mvn archetype:generate "-DarchetypeGroupId=com.github.Tofa2021.MavenArchetypes" "-DarchetypeArtifactId=<selected-archetype>" "-DarchetypeVersion=<archetype-version>" "-DgroupId=<your-group-id>" "-DartifactId=<your-artifact-id>" "-Dversion=<your-version>" "-DinteractiveMode=false"
```
*(Replace `<selected-archetype>`, `<archetype-version>`, `<your-group-id>`, `<your-artifact-id>` and `<your-version>` with the required ones)*

### Option B. Via IntelliJ IDEA
1. Click **File → New → Project...**
2. Select **Maven Archetype** from the left menu.
3. Click **Add...** and enter:
   * **GroupId:** `com.github.Tofa2021.MavenArchetypes`
   * **ArtifactId:** `<selected-archetype>`
   * **Version:** `<archetype-version>`
   * **Repository:** `https://jitpack.io` *(Can be left empty if `settings.xml` in `~/.m2` is configured)*
4. Select the added archetype from the list and click **Create**.

---

## Installing an Archetype and Creating a Project from It
If you want to use the archetypes offline, install them into your local Maven repository first.

### Step 1. Install to Local Repository

#### Option A. Build from Source

```bash
git clone https://github.com/Tofa2021/MavenArchetypes.git
cd MavenArchetypes
mvn clean install
```

#### Option B. Install Prebuilt Files from GitHub Releases
1. Go to the **[Releases](https://github.com/Tofa2021/MavenArchetypes/releases)** page of this repository.
2. Download both files (`.jar` and `.pom`) for the desired archetype.
3. Open a terminal in the folder with the downloaded files and run:

```bash
mvn install:install-file "-Dfile=<selected-archetype>-<archetype-version>.jar" "-DpomFile=<selected-archetype>-<archetype-version>.pom"
```
*(Replace `<selected-archetype>` and `<archetype-version>` with the required ones)*

---

### Step 2. Generate a Project from Local Repository

#### Option A. Via Console (Maven CLI)
After installing the archetype, run in the target directory:

```bash
mvn archetype:generate "-DarchetypeGroupId=io.github.tofa2021" "-DarchetypeArtifactId=<selected-archetype>" "-DarchetypeVersion=<archetype-version>" "-DgroupId=<your-group-id>" "-DartifactId=<your-artifact-id>" "-Dversion=<your-version>" "-DinteractiveMode=false"
```
*(Replace `<selected-archetype>`, `<archetype-version>`, `<your-group-id>`, `<your-artifact-id>` and `<your-version>` with the required ones)*

#### Option B. Via IntelliJ IDEA
1. Click **File → New → Project...**
2. Select **Maven Archetype** from the left menu.
3. Click **Add...** and enter the coordinates of the installed archetype:
   * **GroupId:** `io.github.tofa2021`
   * **ArtifactId:** `<selected-archetype>`
   * **Version:** `<archetype-version>`
4. Select the added archetype from the list and click **Create**.
