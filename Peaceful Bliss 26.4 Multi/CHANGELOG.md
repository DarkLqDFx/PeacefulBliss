# Changelog

## 26.4-1.0.0
- Updated to Minecraft 26.4, for both NeoForge and Fabric. Balm is now required.
- Fixed the "no surface spawns" option, which did nothing on solid ground.
- Fixed a crash on dedicated servers.
- Excluded mobs, and mobs from spawners, trial spawners, events, reinforcements, jockeys and triggers, now stay vanilla when attacked.
- With "Pacify the Nether?" off, every mob in the Nether is vanilla, including ones that came through a portal. The rule follows where the mob is now.
- Mobs keep their aggression when they transform, such as a hoglin turning into a zoglin.
- Fixed mob data staying in memory after mobs unload.
- New option "Pacify the End?" (off by default). It skips the Ender Dragon fight, opens the exit portal and one end gateway, and gives the "Free the End" advancement. Four end crystals on the exit portal then open another gateway, up to 20.
