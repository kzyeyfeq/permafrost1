package com.permafrost.config;

import net.minecraftforge.common.ForgeConfigSpec;

/** Все числа мода живут здесь (файл config/permafrost-common.toml). */
public final class PermafrostConfig {
    public static final ForgeConfigSpec SPEC;

    // ---- погода ----
    public static final ForgeConfigSpec.BooleanValue BLIZZARDS_ENABLED;
    public static final ForgeConfigSpec.IntValue BLIZZARD_CHECK_INTERVAL;
    public static final ForgeConfigSpec.DoubleValue BLIZZARD_CHANCE;
    public static final ForgeConfigSpec.IntValue BLIZZARD_MIN_TICKS;
    public static final ForgeConfigSpec.IntValue BLIZZARD_MAX_TICKS;
    public static final ForgeConfigSpec.IntValue SNOW_ACCUMULATION_HEIGHT;
    public static final ForgeConfigSpec.DoubleValue FOG_FAR;
    public static final ForgeConfigSpec.DoubleValue FOG_NEAR;

    // ---- температура ----
    public static final ForgeConfigSpec.BooleanValue ONLY_IN_PERMAFROST_BIOMES;
    public static final ForgeConfigSpec.DoubleValue BASE_LOSS;
    public static final ForgeConfigSpec.DoubleValue SHELTER_FACTOR;
    public static final ForgeConfigSpec.DoubleValue NIGHT_MULT;
    public static final ForgeConfigSpec.DoubleValue BLIZZARD_MULT;
    public static final ForgeConfigSpec.IntValue WIND_START_Y;
    public static final ForgeConfigSpec.IntValue WIND_RANGE;
    public static final ForgeConfigSpec.DoubleValue WIND_MAX_BONUS;
    public static final ForgeConfigSpec.IntValue DEPTH_START_Y;
    public static final ForgeConfigSpec.DoubleValue DEPTH_LOSS_PER_BLOCK;
    public static final ForgeConfigSpec.DoubleValue WATER_LOSS;
    public static final ForgeConfigSpec.IntValue WET_SECONDS;
    public static final ForgeConfigSpec.DoubleValue WET_LOSS;
    public static final ForgeConfigSpec.DoubleValue HAND_DIG_COST;
    public static final ForgeConfigSpec.DoubleValue TOOL_DIG_COST;

    public static final ForgeConfigSpec.IntValue COLD_BELOW;
    public static final ForgeConfigSpec.IntValue HYPOTHERMIA_BELOW;
    public static final ForgeConfigSpec.IntValue FROSTBITE_BELOW;
    public static final ForgeConfigSpec.DoubleValue HYPOTHERMIA_DAMAGE;
    public static final ForgeConfigSpec.IntValue HYPOTHERMIA_DAMAGE_INTERVAL;
    public static final ForgeConfigSpec.DoubleValue FROSTBITE_DAMAGE;
    public static final ForgeConfigSpec.IntValue FROSTBITE_DAMAGE_INTERVAL;
    public static final ForgeConfigSpec.DoubleValue FROSTBITE_INCOMING_MULT;
    public static final ForgeConfigSpec.DoubleValue MINING_MULT_COLD;
    public static final ForgeConfigSpec.DoubleValue MINING_MULT_HYPOTHERMIA;
    public static final ForgeConfigSpec.DoubleValue MINING_MULT_FROSTBITE;

    static {
        ForgeConfigSpec.Builder b = new ForgeConfigSpec.Builder();

        b.comment("Метели и снег").push("weather");
        BLIZZARDS_ENABLED = b.comment("Включить частые метели в мире Вечной мерзлоты")
                .define("blizzardsEnabled", true);
        BLIZZARD_CHECK_INTERVAL = b.comment("Как часто (в тиках) проверять, не начать ли метель")
                .defineInRange("checkIntervalTicks", 200, 20, 100000);
        BLIZZARD_CHANCE = b.comment("Шанс начала метели при каждой проверке (0..1)")
                .defineInRange("chancePerCheck", 0.25, 0.0, 1.0);
        BLIZZARD_MIN_TICKS = b.comment("Минимальная длительность метели (тики)")
                .defineInRange("minDurationTicks", 3000, 100, 1000000);
        BLIZZARD_MAX_TICKS = b.comment("Максимальная длительность метели (тики)")
                .defineInRange("maxDurationTicks", 9000, 100, 1000000);
        SNOW_ACCUMULATION_HEIGHT = b.comment("Правило snowAccumulationHeight (слоёв снега при метели). 0 = не трогать правило")
                .defineInRange("snowAccumulationHeight", 2, 0, 8);
        FOG_FAR = b.comment("Дальность тумана в метель, блоков (клиент)")
                .defineInRange("blizzardFogFar", 28.0, 4.0, 256.0);
        FOG_NEAR = b.comment("Начало тумана в метель, блоков (клиент)")
                .defineInRange("blizzardFogNear", 0.0, 0.0, 128.0);
        b.pop();

        b.comment("Температура игрока (шкала 0-100, значения в секунду)").push("warmth");
        ONLY_IN_PERMAFROST_BIOMES = b.comment("Холод работает только в биомах мода (чтобы не ломать обычные миры)")
                .define("onlyInPermafrostBiomes", true);
        BASE_LOSS = b.comment("Базовая потеря температуры на улице в секунду. 0.15 = до отметки 'Холодно' примерно за 4.5 минуты")
                .defineInRange("baseLossPerSecond", 0.15, 0.0, 10.0);
        SHELTER_FACTOR = b.comment("Множитель потери под крышей/под землёй (метель, ночь и ветер там не действуют)")
                .defineInRange("shelterFactor", 0.7, 0.0, 5.0);
        NIGHT_MULT = b.comment("Множитель потери ночью")
                .defineInRange("nightMultiplier", 1.5, 0.0, 10.0);
        BLIZZARD_MULT = b.comment("Множитель потери в метель")
                .defineInRange("blizzardMultiplier", 1.6, 0.0, 10.0);
        WIND_START_Y = b.comment("С какой высоты начинается ветер")
                .defineInRange("windStartY", 100, -64, 320);
        WIND_RANGE = b.comment("На сколько блоков выше windStartY ветер достигает максимума")
                .defineInRange("windRangeBlocks", 100, 1, 400);
        WIND_MAX_BONUS = b.comment("Максимальная добавка к потере от ветра (0.6 = +60%)")
                .defineInRange("windMaxBonus", 0.6, 0.0, 5.0);
        DEPTH_START_Y = b.comment("Ниже этой высоты под землёй становится холоднее")
                .defineInRange("depthStartY", 50, -64, 320);
        DEPTH_LOSS_PER_BLOCK = b.comment("Добавка к потере в секунду за каждый блок глубже depthStartY")
                .defineInRange("depthLossPerBlock", 0.002, 0.0, 1.0);
        WATER_LOSS = b.comment("Дополнительная потеря в секунду, пока игрок в воде")
                .defineInRange("waterLossPerSecond", 2.0, 0.0, 50.0);
        WET_SECONDS = b.comment("Сколько секунд одежда остаётся мокрой после воды")
                .defineInRange("wetSeconds", 30, 0, 3600);
        WET_LOSS = b.comment("Дополнительная потеря в секунду в мокрой одежде")
                .defineInRange("wetLossPerSecond", 0.4, 0.0, 50.0);
        HAND_DIG_COST = b.comment("Потеря температуры в секунду при копании снега руками")
                .defineInRange("handDigCostPerSecond", 1.0, 0.0, 50.0);
        TOOL_DIG_COST = b.comment("Потеря температуры в секунду при копании снега лопатой")
                .defineInRange("toolDigCostPerSecond", 0.3, 0.0, 50.0);

        COLD_BELOW = b.comment("Ниже этого значения стадия 'Холодно'")
                .defineInRange("coldBelow", 60, 1, 100);
        HYPOTHERMIA_BELOW = b.comment("Ниже этого значения стадия 'Переохлаждение'")
                .defineInRange("hypothermiaBelow", 40, 1, 100);
        FROSTBITE_BELOW = b.comment("Ниже этого значения стадия 'Обморожение'")
                .defineInRange("frostbiteBelow", 20, 1, 100);
        HYPOTHERMIA_DAMAGE = b.comment("Урон от переохлаждения (1.0 = полсердца)")
                .defineInRange("hypothermiaDamage", 1.0, 0.0, 100.0);
        HYPOTHERMIA_DAMAGE_INTERVAL = b.comment("Раз в сколько секунд наносится урон переохлаждения")
                .defineInRange("hypothermiaDamageIntervalSeconds", 10, 1, 600);
        FROSTBITE_DAMAGE = b.comment("Урон от обморожения")
                .defineInRange("frostbiteDamage", 2.0, 0.0, 100.0);
        FROSTBITE_DAMAGE_INTERVAL = b.comment("Раз в сколько секунд наносится урон обморожения")
                .defineInRange("frostbiteDamageIntervalSeconds", 5, 1, 600);
        FROSTBITE_INCOMING_MULT = b.comment("Множитель входящего урона при обморожении")
                .defineInRange("frostbiteIncomingDamageMultiplier", 1.2, 1.0, 10.0);
        MINING_MULT_COLD = b.comment("Множитель скорости добычи на стадии 'Холодно'")
                .defineInRange("miningSpeedCold", 0.8, 0.05, 1.0);
        MINING_MULT_HYPOTHERMIA = b.comment("Множитель скорости добычи на стадии 'Переохлаждение'")
                .defineInRange("miningSpeedHypothermia", 0.6, 0.05, 1.0);
        MINING_MULT_FROSTBITE = b.comment("Множитель скорости добычи на стадии 'Обморожение'")
                .defineInRange("miningSpeedFrostbite", 0.5, 0.05, 1.0);
        b.pop();

        SPEC = b.build();
    }

    private PermafrostConfig() {}
}
