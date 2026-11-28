from androguard.core.apk import APK
from androguard.core.dex import DEX
from androguard.util import set_log
from pathlib import Path
import json

set_log("ERROR")

APK_PATH = Path("original/sf2.apk")

a = APK(str(APK_PATH))
d = [DEX(dex_bytes, using_api=a.get_target_sdk_version()) for dex_bytes in a.get_all_dex()]

result = {
    "package": a.get_package(),
    "app_name": a.get_app_name(),
    "version_name": a.get_androidversion_name(),
    "version_code": a.get_androidversion_code(),
    "permissions": sorted(a.get_permissions()),
    "activities": sorted(a.get_activities()),
    "services": sorted(a.get_services()),
    "receivers": sorted(a.get_receivers()),
    "providers": sorted(a.get_providers()),
    "dex_count": len(d),
    "classes": []
}

for dex in d:
    for cls in dex.get_classes():
        result["classes"].append(cls.get_name())

Path("analysis/androguard-report.json").write_text(
    json.dumps(result, indent=2, default=str)
)

print(json.dumps(result, indent=2, default=str))
print("\nReport saved: analysis/androguard-report.json")
