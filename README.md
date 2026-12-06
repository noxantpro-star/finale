# Cataclysm (Fabric 1.21.1)

Nine cataclysms with fully custom client-side rendering (procedural textures, own core shader, animated flipbook fire/smoke,
bloom, color grading, sounds, camera shake). **Install the mod on both client and server** (+ Fabric API).

| Cataclysm | What it does |
|---|---|
| Meteor | Fireball from space, crater, mushroom cloud, fire rain |
| Tsunami | One huge breaking wave that rolls toward you, flooding behind it |
| Hurricane | Giant storm with funnel, rain curtains, lightning, flying debris |
| Nuke | Falling bomb, flash, shockwave, mushroom cloud |
| Earthquake | Glowing fissures, collapsing buildings, flying rocks |
| Meltdown | Reactor blast, plume, then a lasting radiation zone |
| Smite | A divine lightning beam hits the ground (purple sky) |
| Judgement | A golden pentagram charges, beams of light rise, holy blast |
| Mothership | An alien ship hovers, tractor beam lifts everything, then blows |

## Cataclysm Wand
`/cataclysm wand` (or Creative > Tools & Utilities). Right-click to open the custom menu:
pick a power level (I-V), then click a cataclysm. STOP ALL and a block-damage toggle are at the bottom. Operators only (level 2).

## Commands (operators)
`/cataclysm <meteor|tsunami|hurricane|nuke|earthquake|meltdown|smite|judgement|mothership> [level 1-5] [x y z]`
`/cataclysm stop` | `/cataclysm destruction <true|false>` | `/cataclysm particles <true|false>` | `/cataclysm wand`
(`/catastrophe` still works as an alias.) Without coordinates the block you look at is used; the tsunami starts in front of you.

## Your own textures
Drop PNGs into `src/main/resources/assets/catastrophes/textures/fx/`: `firea.png` / `smokea.png` (4x4 atlas = 16 frames),
`glow.png`, `beam.png`, `ring.png`, `rays.png`, `wave.png`, `storm.png`, `cloudt.png`, `penta.png`, `ship.png`. They replace the generated ones.

## Build
GitHub Actions with JDK 25 (see workflow) or `./gradlew build`. Use the jar without `-sources`.
