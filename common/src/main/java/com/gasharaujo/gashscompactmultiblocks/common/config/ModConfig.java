package com.gasharaujo.gashscompactmultiblocks.common.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.gasharaujo.gashscompactmultiblocks.GashsCompactMultiblocks;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class ModConfig {
    public static final ModConfig INSTANCE = new ModConfig();
    public static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public final Set<String> blockedBlocks = new HashSet<>(Arrays.asList(
        "enderchest:ender_chest",
        "enderstorage:ender_chest",
        "linkedchests:linked_chest",
        "dimstorage:dim_storage"
    ));

    public int simulationCount = 20;
    public int maxSimulationTicks = 72000;
    public int creativeBatteryChargeTicks = 100;
    public int faceEnergyCapacity = 100_000;
    public int faceItemSlots = 9;
    public int faceFluidBuckets = 16;
    public int mainInventorySize = 54;

    private Path configFile;

    public void load(Path configDir) {
        this.configFile = configDir.resolve(GashsCompactMultiblocks.MOD_ID + ".json");
        if (!Files.exists(configFile.getParent())) {
            try { Files.createDirectories(configFile.getParent()); } catch (IOException ignored) {}
        }
        if (Files.exists(configFile)) {
            try (Reader r = Files.newBufferedReader(configFile)) {
                JsonObject obj = JsonParser.parseReader(r).getAsJsonObject();
                if (obj.has("blockedBlocks")) {
                    blockedBlocks.clear();
                    for (var e : obj.getAsJsonArray("blockedBlocks")) blockedBlocks.add(e.getAsString());
                }
                simulationCount = obj.has("simulationCount") ? obj.get("simulationCount").getAsInt() : 20;
                maxSimulationTicks = obj.has("maxSimulationTicks") ? obj.get("maxSimulationTicks").getAsInt() : 72000;
                creativeBatteryChargeTicks = obj.has("creativeBatteryChargeTicks") ? obj.get("creativeBatteryChargeTicks").getAsInt() : 100;
                faceEnergyCapacity = obj.has("faceEnergyCapacity") ? obj.get("faceEnergyCapacity").getAsInt() : 100000;
                faceItemSlots = obj.has("faceItemSlots") ? obj.get("faceItemSlots").getAsInt() : 9;
                faceFluidBuckets = obj.has("faceFluidBuckets") ? obj.get("faceFluidBuckets").getAsInt() : 16;
                mainInventorySize = obj.has("mainInventorySize") ? obj.get("mainInventorySize").getAsInt() : 54;
            } catch (Exception ignored) { save(); }
        } else {
            save();
        }
    }

    public void save() {
        if (configFile == null) return;
        try {
            JsonObject obj = new JsonObject();
            var bb = new com.google.gson.JsonArray();
            for (String s : blockedBlocks) bb.add(s);
            obj.add("blockedBlocks", bb);
            obj.addProperty("simulationCount", simulationCount);
            obj.addProperty("maxSimulationTicks", maxSimulationTicks);
            obj.addProperty("creativeBatteryChargeTicks", creativeBatteryChargeTicks);
            obj.addProperty("faceEnergyCapacity", faceEnergyCapacity);
            obj.addProperty("faceItemSlots", faceItemSlots);
            obj.addProperty("faceFluidBuckets", faceFluidBuckets);
            obj.addProperty("mainInventorySize", mainInventorySize);
            Files.createDirectories(configFile.getParent());
            try (Writer w = Files.newBufferedWriter(configFile)) {
                GSON.toJson(obj, w);
            }
        } catch (IOException ignored) {}
    }

    public boolean isBlocked(String blockId) {
        return blockedBlocks.contains(blockId);
    }
}
