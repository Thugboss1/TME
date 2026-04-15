// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore.events;

import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.gen.structure.StructureVillagePieces;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldEntitySpawner;
import net.minecraft.advancements.PlayerAdvancements;
import java.io.IOException;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.stream.JsonReader;
import java.io.Reader;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.advancements.FunctionManager;
import net.minecraft.advancements.AdvancementList;
import net.minecraft.advancements.Advancement;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.world.World;
import net.minecraft.world.gen.MapGenBase;

public class BNBEventFactory
{
    public static boolean onMapGenGenerate(final MapGenBase mapGen, final World world) {
        return MinecraftForge.EVENT_BUS.post((Event)new MapGenEvent.Generate(mapGen, world));
    }
    
    public static boolean onStructureGenerate(final MapGenStructure structure, final World world) {
        return MinecraftForge.EVENT_BUS.post((Event)new MapGenStructureEvent.GenerateStructure(world, structure));
    }
    
    public static boolean onIsInsideStructure(final MapGenStructure structure, final World world) {
        return MinecraftForge.EVENT_BUS.post((Event)new MapGenStructureEvent.IsInsideStructure(world, structure));
    }
    
    public static boolean onIsPositionInStructure(final MapGenStructure structure, final World world) {
        return MinecraftForge.EVENT_BUS.post((Event)new MapGenStructureEvent.IsPositionInStructure(world, structure));
    }
    
    public static boolean onGetClosestStrongholdPos(final MapGenStructure structure, final World world) {
        return MinecraftForge.EVENT_BUS.post((Event)new MapGenStructureEvent.GetClosestStrongholdPos(world, structure));
    }
    
    public static IChunkGenerator onCreateChunkGenerator(final IChunkGenerator chunkGenerator, final WorldProvider worldProvider) {
        final WorldProviderEvent.CreateChunkGenerator event = new WorldProviderEvent.CreateChunkGenerator(chunkGenerator, worldProvider);
        MinecraftForge.EVENT_BUS.post((Event)event);
        return event.chunkGenerator;
    }
    
    public static void onRegisterWorldPre(final WorldProvider worldProvider, final World world) {
        MinecraftForge.EVENT_BUS.post((Event)new WorldProviderEvent.RegisterWorld.Pre(worldProvider, world));
    }
    
    public static void onRegisterWorldPost(final WorldProvider worldProvider) {
        MinecraftForge.EVENT_BUS.post((Event)new WorldProviderEvent.RegisterWorld.Post(worldProvider));
    }
    
    public static void onInitDamageSource(final DamageSource source) {
        MinecraftForge.EVENT_BUS.post((Event)new DamageSourceEvent.Init(source));
    }
    
    public static ActionResult<ItemStack> onUseItemRightClick(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack itemStack = player.func_184586_b(hand);
        final OnItemRightClickEvent event = new OnItemRightClickEvent(world, player, itemStack, hand);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            return (ActionResult<ItemStack>)new ActionResult(event.getEnumResult(), (Object)itemStack);
        }
        return (ActionResult<ItemStack>)itemStack.func_77973_b().func_77659_a(world, player, hand);
    }
    
    public static void onAdvancementBuildPre(final Map<ResourceLocation, Advancement.Builder> advancementMap) {
        MinecraftForge.EVENT_BUS.post((Event)new AdvancementBuildEvent.Pre(advancementMap));
    }
    
    public static void onAdvancementBuildPost(final AdvancementList advancementList) {
        MinecraftForge.EVENT_BUS.post((Event)new AdvancementBuildEvent.Post(advancementList));
    }
    
    public static void onFunctionReloadPost(final FunctionManager manager) {
        MinecraftForge.EVENT_BUS.post((Event)new FunctionReloadEvent.Post(manager));
    }
    
    public static void onAdvancementCriterionCompleted(final EntityPlayerMP player, final Advancement advancement, final AdvancementProgress progress) {
        MinecraftForge.EVENT_BUS.post((Event)new AdvancementCriterionCompletedEvent(player, advancement, progress));
    }
    
    public static AdvancementAboutToLoadEvent onAdvancementAboutToLoad(final Reader reader, final ResourceLocation location) throws IOException {
        final JsonReader jsonReader = new JsonReader(reader);
        jsonReader.setLenient(false);
        final JsonParser parser = new JsonParser();
        final JsonElement json = parser.parse(jsonReader);
        final AdvancementAboutToLoadEvent event = new AdvancementAboutToLoadEvent(location, json);
        return event;
    }
    
    public static boolean onCriterionGranted(final PlayerAdvancements playerAdvancements, final Advancement advancement, final String criterionName) {
        return MinecraftForge.EVENT_BUS.post((Event)new GrantCriterionEvent(playerAdvancements, advancement, criterionName));
    }
    
    public static boolean onWorldServerTickPre() {
        return MinecraftForge.EVENT_BUS.post((Event)new WorldServerEvent.Tick.Pre());
    }
    
    public static boolean onWorldServerUpdateEntitiesPre() {
        return MinecraftForge.EVENT_BUS.post((Event)new WorldServerEvent.UpdateEntities.Pre());
    }
    
    public static boolean onMinecraftServerPostTickEvent() {
        return MinecraftForge.EVENT_BUS.post((Event)new MinecraftServerPostTickEvent());
    }
    
    public static void test(final boolean bool) {
        if (!bool) {
            test2();
        }
    }
    
    public static void test2() {
    }
    
    public static boolean onAdvancementVisibilityEvent(final Advancement advancement, final PlayerAdvancements advancements) {
        return MinecraftForge.EVENT_BUS.post((Event)new AdvancementVisibilityEvent(advancement, advancements));
    }
    
    public static boolean onAdvancementCompletionEvent(final AdvancementProgress progress) {
        return MinecraftForge.EVENT_BUS.post((Event)new AdvancementCompletionEvent(progress));
    }
    
    public static void onHurtCameraEffectEvent() {
        if (MinecraftForge.EVENT_BUS.post((Event)new HurtCameraEffectEvent())) {
            return;
        }
    }
    
    public static int onMobSpawningEvent(final WorldEntitySpawner spawner, final WorldServer server, final boolean spawnHostileMobs, final boolean spawnPeacefulMobs, final boolean spawnOnSetTickRate) {
        if (!MinecraftForge.EVENT_BUS.post((Event)new MobSpawningEvent(spawner, server, spawnHostileMobs, spawnPeacefulMobs, spawnOnSetTickRate))) {
            return spawner.func_77192_a(server, spawnHostileMobs, spawnPeacefulMobs, spawnOnSetTickRate);
        }
        return 0;
    }
    
    public static boolean onStructureVillageFillBlocksDown(final StructureVillagePieces.Village piece, final World world, final IBlockState state, final int x, final int y, final int z, final StructureBoundingBox boundingBox) {
        return MinecraftForge.EVENT_BUS.post((Event)new StructureVillageFillBlocksDownEvent(piece, world, state, x, y, z, boundingBox));
    }
    
    public static int onVillageGetAverageGroundLevel(final StructureVillagePieces.Village piece, final World world, final StructureBoundingBox boundingBox) {
        final StructureVillageGetAverageGroundLevelEvent event = new StructureVillageGetAverageGroundLevelEvent(piece, world, boundingBox);
        MinecraftForge.EVENT_BUS.post((Event)event);
        return event.averageGroundLevel;
    }
}
