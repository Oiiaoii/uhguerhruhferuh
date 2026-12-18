# Barry Playground (Android)
WebView app: offline Luau runner/debugger + offline 3D Studio (PC mode, Shift Lock, animations).
Build: push this folder to a GitHub repo -> Actions -> "Build Barry Playground APK" -> download artifact `BarryPlayground-APK`.
The page lives in app/src/main/assets/index.html (libs in assets/libs).

## 3D Studio (v1.9)
- Hitboxes: Ball/Cylinder are true round shapes, rotated parts use exact oriented boxes, fast falls use sub-stepping. Test/View tab -> Hitboxes draws the real collision shapes.
- Animation tab: keyframe editor for parts (position/rotation/size, loop, easing, auto-play). Plays in Play and Run; the player rides moving platforms.
- Test tab: Play, Play Here, Run (physics only), Stop, Hitboxes, Wireframe.
- Play emotes: Z wave, X dance, C cheer, V point (or the Emotes button).
- Explorer -> Lighting: ClockTime, Brightness, FogEnd, GlobalShadows, Ambient.
- Ctrl+C / X / V copy, cut, paste. Properties: Shape switcher, Mass, CastShadow, Rotate 90, Flip, Drop.
