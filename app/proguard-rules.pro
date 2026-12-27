# Preserve Android system entry points
-keep public class com.aman.oneplusvideotoolbox.service.** { *; }
-keep public class com.aman.oneplusvideotoolbox.ui.MainActivity { *; }
-keep public class com.aman.oneplusvideotoolbox.ui.ProjectionConsentActivity { *; }
-keep public class com.aman.oneplusvideotoolbox.VideoToolboxApp { *; }

# Keep data models referenced via serialization helpers
-keepclassmembers class com.aman.oneplusvideotoolbox.data.model.** { *; }
