# ChurchPresenter — PowerShell Run Commands

## One-Time Setup (if not already done)

```powershell
# Set Java and Gradle paths (adjust if your paths differ)
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot"
$env:GRADLE_HOME = "C:\tools\gradle-9.9.4"
$env:PATH = "$env:JAVA_HOME\bin;$env:GRADLE_HOME\bin;$env:PATH"

# Verify
java -version
gradle --version
```

## Build & Run

```powershell
cd "C:\Users\MERCIJAY DSOC III\ChurchPresenter-clone"

# Quick compile check
gradle :composeApp:compileKotlinJvm

# Run the app
gradle :composeApp:run
```

## If Build Fails / Stale State

```powershell
# Stop any running Gradle daemons
gradle --stop

# Clean and rebuild
gradle clean :composeApp:compileKotlinJvm --rerun-tasks

# Then run
gradle :composeApp:run
```

## Force Dev Window (single monitor / no DeckLink)

```powershell
$env:CHURCHPRESENTER_FORCE_DEV_WINDOW = "true"
gradle :composeApp:run
```

## Useful Aliases (add to your PowerShell profile)

```powershell
# Add to $PROFILE (run: notepad $PROFILE)
function cp-build { 
    cd "C:\Users\MERCIJAY DSOC III\ChurchPresenter-clone"
    $env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot"
    $env:GRADLE_HOME = "C:\tools\gradle-9.9.4"
    $env:PATH = "$env:JAVA_HOME\bin;$env:GRADLE_HOME\bin;$env:PATH"
    gradle :composeApp:compileKotlinJvm
}

function cp-run { 
    cd "C:\Users\MERCIJAY DSOC III\ChurchPresenter-clone"
    $env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot"
    $env:GRADLE_HOME = "C:\tools\gradle-9.9.4"
    $env:PATH = "$env:JAVA_HOME\bin;$env:GRADLE_HOME\bin;$env:PATH"
    gradle :composeApp:run
}

function cp-clean { 
    cd "C:\Users\MERCIJAY DSOC III\ChurchPresenter-clone"
    $env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot"
    $env:GRADLE_HOME = "C:\tools\gradle-9.9.4"
    $env:PATH = "$env:JAVA_HOME\bin;$env:GRADLE_HOME\bin;$env:PATH"
    gradle --stop
    gradle clean :composeApp:compileKotlinJvm --rerun-tasks
}
```

Then just run `cp-run` from anywhere.