[Setup]
AppName=JZ HR Pro
AppVersion=1.0\nLicenseFile=..\\LICENCIA-DEMO.txt
DefaultDirName={localappdata}\Programs\JZ-HR-Pro
DefaultGroupName=JZ HR Pro
PrivilegesRequired=lowest
OutputDir=..\output
OutputBaseFilename=JZ-HR-Pro-Setup
Compression=lzma2
SolidCompression=yes
UninstallDisplayIcon={app}\JZ-HR-Pro.exe

[Files]
Source: "..\image\JZ-HR-Pro\*"; DestDir: "{app}"; Flags: ignoreversion recursesubdirs createallsubdirs

[Icons]
Name: "{group}\JZ HR Pro"; Filename: "{app}\JZ-HR-Pro.exe"; WorkingDir: "{app}"
Name: "{autodesktop}\JZ HR Pro"; Filename: "{app}\JZ-HR-Pro.exe"; WorkingDir: "{app}"

[Run]
Filename: "{app}\JZ-HR-Pro.exe"; Description: "Abrir JZ HR Pro"; Flags: nowait postinstall skipifsilent
