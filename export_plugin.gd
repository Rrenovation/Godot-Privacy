@tool
extends EditorPlugin

var export_plugin: AndroidExportPlugin

func _enter_tree():
	export_plugin = AndroidExportPlugin.new()
	add_export_plugin(export_plugin)
	
func _exit_tree():
	remove_export_plugin(export_plugin)
	export_plugin = null

class AndroidExportPlugin extends EditorExportPlugin:
	var _plugin_name = "Privacy-v4"

	func _supports_platform(platform):
		if platform is EditorExportPlatformAndroid:
			return true
		return false

	func _export_begin(features: PackedStringArray, is_debug: bool, path: String, flags: int) -> void:
		var file_path = "res://addons/privacy-v4/Java/"
		var list = DirAccess.get_files_at(file_path)
		var build_directory = "%s/build/src/com/godot/game/" % get_export_preset().get_or_env("gradle_build/gradle_build_directory", "res://android/")
		for file_name in list:
			DirAccess.copy_absolute(file_path + file_name, build_directory + file_name)


	func _get_android_manifest_application_element_contents(platform: EditorExportPlatform, debug: bool) -> String:
		return """<activity android:name=".PrivacyActivity"
			android:exported="true">
			<intent-filter>
				<action android:name="android.intent.action.MAIN" />
				<category android:name="android.intent.category.LAUNCHER" />
			</intent-filter>
		</activity>"""

	func _get_name() -> String:
		return _plugin_name
