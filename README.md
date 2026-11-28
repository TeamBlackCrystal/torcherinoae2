# Torcherino AE2 Addon

A Minecraft 1.7.10 Forge addon that lets [Torcherino (GTNH)](https://github.com/czqwq/Torcherino-GTNH) torches accelerate
Applied Energistics 2 processing machines.

## What it does

Torches speed up these AE2 machines:

- Inscriber
- Advanced Inscriber
- Crystal Growth Chamber
- Molecular Assembler

Network machines (interfaces, drives, IO ports, …) are not affected.

Each accelerated tick runs one normal machine tick, so the machine uses AE power for every extra tick as usual.
A machine with no power or no work is not accelerated.

## Requirements

- [Torcherino (GTNH)](https://github.com/czqwq/Torcherino-GTNH)
- [Applied Energistics 2 Unofficial (GTNH)](https://github.com/GTNewHorizons/Applied-Energistics-2-Unofficial)
- [UniMixins](https://github.com/LegacyModdingMC/UniMixins)

The addon only runs on the server. Clients can join without it.

## Configuration

`config/torcherinoae2.cfg`:

- `enableAE2Acceleration` (default `true`): set to `false` to turn the acceleration off.

## Compatibility

The `akari_custom` branch of Torcherino already contains the same AE2 acceleration. Do not install this addon together with it.

## Building

Requires JDK 21.

```
./gradlew spotlessApply build
```

## License

MIT. The build setup is based on [GTNewHorizons/ExampleMod1.7.10](https://github.com/GTNewHorizons/ExampleMod1.7.10) (MIT).
