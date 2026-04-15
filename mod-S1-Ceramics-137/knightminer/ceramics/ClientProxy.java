// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics;

import knightminer.ceramics.library.Util;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemBlock;
import net.minecraft.client.renderer.block.statemap.StateMap;
import java.util.Iterator;
import net.minecraft.init.Blocks;
import knightminer.ceramics.blocks.BlockEnumBase;
import net.minecraft.util.IStringSerializable;
import knightminer.ceramics.blocks.IBlockEnum;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.init.Items;
import net.minecraft.client.renderer.color.BlockColors;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.EnumDyeColor;
import knightminer.ceramics.items.ItemClayUnfired;
import knightminer.ceramics.items.ItemClayBucket;
import net.minecraft.item.Item;
import knightminer.ceramics.blocks.BlockEnumSlabBase;
import knightminer.ceramics.library.client.RenameStateMapper;
import knightminer.ceramics.library.client.IgnoreAllStateMapper;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.block.properties.PropertyEnum;
import knightminer.ceramics.library.client.PropertyStateMapper;
import knightminer.ceramics.blocks.BlockClayWall;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.Block;
import knightminer.ceramics.blocks.BlockStained;
import net.minecraftforge.client.event.ModelRegistryEvent;
import knightminer.ceramics.client.ChannelRenderer;
import knightminer.ceramics.tileentity.TileChannel;
import knightminer.ceramics.client.FaucetRenderer;
import knightminer.ceramics.tileentity.TileFaucet;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import knightminer.ceramics.client.BarrelRenderer;
import knightminer.ceramics.tileentity.TileBarrel;
import knightminer.ceramics.library.Config;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;

public class ClientProxy extends CommonProxy
{
    public static Minecraft minecraft;
    private static final ResourceLocation FAUCET_CLAY;
    private static final ResourceLocation CHANNEL_CLAY;
    
    @Override
    public void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)this);
        if (Config.barrelEnabled) {
            ClientRegistry.bindTileEntitySpecialRenderer((Class)TileBarrel.class, (TileEntitySpecialRenderer)new BarrelRenderer());
        }
        if (Config.faucetEnabled) {
            ClientRegistry.bindTileEntitySpecialRenderer((Class)TileFaucet.class, (TileEntitySpecialRenderer)new FaucetRenderer());
            ClientRegistry.bindTileEntitySpecialRenderer((Class)TileChannel.class, (TileEntitySpecialRenderer)new ChannelRenderer());
        }
    }
    
    @SubscribeEvent
    public void registerModels(final ModelRegistryEvent event) {
        this.ignoreProperty((IProperty<?>)BlockStained.COLOR, Ceramics.porcelain, Ceramics.porcelainBarrel, Ceramics.porcelainBarrelExtension);
        ModelLoader.setCustomStateMapper((Block)Ceramics.clayWall, (IStateMapper)new PropertyStateMapper("clay_wall", BlockClayWall.TYPE, true));
        if (Config.porcelainEnabled) {
            this.registerItemModel(Ceramics.faucet);
            this.registerItemModel(Ceramics.channel);
            ModelLoader.setCustomStateMapper(Ceramics.channel, (IStateMapper)IgnoreAllStateMapper.INSTANCE);
        }
        else {
            this.registerItemModel(Ceramics.faucet, ClientProxy.FAUCET_CLAY);
            this.registerItemModel(Ceramics.channel, ClientProxy.CHANNEL_CLAY);
            ModelLoader.setCustomStateMapper(Ceramics.faucet, (IStateMapper)new RenameStateMapper(ClientProxy.FAUCET_CLAY));
            ModelLoader.setCustomStateMapper(Ceramics.channel, (IStateMapper)new IgnoreAllStateMapper(ClientProxy.CHANNEL_CLAY));
        }
        this.registerItemModels(Ceramics.claySoft);
        this.registerItemModels(Ceramics.clayHard);
        this.registerItemModels(Ceramics.rainbowClay);
        this.registerItemModels((BlockEnumSlabBase<Enum>)Ceramics.claySlab);
        this.registerItemModels(Ceramics.clayWall);
        this.registerItemModel(Ceramics.stairsPorcelainBricks);
        this.registerItemModel(Ceramics.stairsDarkBricks);
        this.registerItemModel(Ceramics.stairsGoldenBricks);
        this.registerItemModel(Ceramics.stairsMarineBricks);
        this.registerItemModel(Ceramics.stairsDragonBricks);
        this.registerItemModel(Ceramics.stairsLavaBricks);
        this.registerItemModel(Ceramics.stairsRainbowBricks);
        this.registerItemModel(Ceramics.stairsMonochromeBricks);
        this.registerItemModel(Ceramics.porcelain);
        this.registerItemModel(Ceramics.porcelainBarrel);
        this.registerItemModel(Ceramics.porcelainBarrelExtension);
        this.registerItemModel(Ceramics.clayBucket);
        this.registerItemModel(Ceramics.clayBucketBlock);
        this.registerItemModel(Ceramics.clayShears);
        for (final ItemClayBucket.SpecialFluid fluid : ItemClayBucket.SpecialFluid.values()) {
            if (fluid != ItemClayBucket.SpecialFluid.EMPTY) {
                this.registerItemModel(Ceramics.clayBucket, fluid.getMeta(), fluid.getName());
            }
        }
        this.registerItemModel(Ceramics.clayHelmet);
        this.registerItemModel(Ceramics.clayChestplate);
        this.registerItemModel(Ceramics.clayLeggings);
        this.registerItemModel(Ceramics.clayBoots);
        this.registerItemModel(Ceramics.clayHelmetRaw);
        this.registerItemModel(Ceramics.clayChestplateRaw);
        this.registerItemModel(Ceramics.clayLeggingsRaw);
        this.registerItemModel(Ceramics.clayBootsRaw);
        for (final ItemClayUnfired.UnfiredType type : ItemClayUnfired.UnfiredType.values()) {
            this.registerItemModel(Ceramics.clayUnfired, type.getMeta(), type.getTextureName());
        }
        this.registerItemModel(Ceramics.clayBarrel, 0, "extension=false");
        this.registerItemModel(Ceramics.clayBarrel, 1, "extension=true");
        this.registerItemModel(Ceramics.clayBarrelUnfired, 0, "extension=false,type=clay");
        this.registerItemModel(Ceramics.clayBarrelUnfired, 1, "extension=true,type=clay");
        this.registerItemModel(Ceramics.clayBarrelUnfired, 2, "extension=false,type=porcelain");
        this.registerItemModel(Ceramics.clayBarrelUnfired, 3, "extension=true,type=porcelain");
        for (final EnumDyeColor type2 : EnumDyeColor.values()) {
            this.registerItemModel(Ceramics.clayBarrelStained, type2.func_176765_a(), "color=" + type2.func_176610_l());
            this.registerItemModel(Ceramics.clayBarrelStainedExtension, type2.func_176765_a(), "color=" + type2.func_176610_l());
        }
    }
    
    @Override
    public void init() {
        final BlockColors blockColors = ClientProxy.minecraft.func_184125_al();
        final Block[] blocks = { Ceramics.porcelain, Ceramics.porcelainBarrel, Ceramics.porcelainBarrelExtension };
        blockColors.func_186722_a((state, access, pos, tintIndex) -> ((BlockStained.StainedColor)state.func_177229_b((IProperty)BlockStained.COLOR)).getColor(), blocks);
        ClientProxy.minecraft.getItemColors().func_186731_a((stack, tintIndex) -> {
            final IBlockState iblockstate = ((ItemBlock)stack.func_77973_b()).func_179223_d().func_176203_a(stack.func_77960_j());
            return blockColors.func_186724_a(iblockstate, (IBlockAccess)null, (BlockPos)null, tintIndex);
        }, blocks);
    }
    
    private void registerItemModel(final Item item) {
        if (item != null && item != Items.field_190931_a) {
            this.registerItemModel(item, item.getRegistryName());
        }
    }
    
    private void registerItemModel(final Block block) {
        this.registerItemModel(Item.func_150898_a(block));
    }
    
    private void registerItemModel(final Block block, final ResourceLocation location) {
        this.registerItemModel(Item.func_150898_a(block), location);
    }
    
    private void registerItemModel(final Item item, final ResourceLocation location) {
        if (item != null && item != Items.field_190931_a) {
            ModelLoader.setCustomMeshDefinition(item, (ItemMeshDefinition)new ItemMeshDefinition() {
                @Nonnull
                public ModelResourceLocation func_178113_a(@Nonnull final ItemStack stack) {
                    return new ModelResourceLocation(location, "inventory");
                }
            });
            ModelLoader.registerItemVariants(item, new ResourceLocation[] { location });
        }
    }
    
    private void registerItemModel(final Item item, final int meta, final String name) {
        if (item != null && item != Items.field_190931_a) {
            final ResourceLocation location = item.getRegistryName();
            ModelLoader.setCustomModelResourceLocation(item, meta, new ModelResourceLocation(location, name));
        }
    }
    
    private void registerItemModel(final Block block, final int meta, final String name) {
        this.registerItemModel(Item.func_150898_a(block), meta, name);
    }
    
    private <B extends Block & IBlockEnum<T>, T extends Enum<T> & IStringSerializable & BlockEnumBase.IEnumMeta> void registerItemModels(final B block) {
        this.registerItemModels(block, "");
    }
    
    private <T extends Enum<T> & IStringSerializable & BlockEnumBase.IEnumMeta> void registerItemModels(final BlockEnumSlabBase<T> block) {
        this.registerItemModels(block, "half=bottom,");
    }
    
    private <B extends Block & IBlockEnum<T>, T extends Enum<T> & IStringSerializable & BlockEnumBase.IEnumMeta> void registerItemModels(final B block, final String prefix) {
        if (block != null && block != Blocks.field_150350_a) {
            final PropertyEnum<T> prop = block.getMappingProperty();
            for (final T value : prop.func_177700_c()) {
                this.registerItemModel(block, value.getMeta(), prefix + prop.func_177701_a() + "=" + value.func_176610_l());
            }
        }
    }
    
    private void ignoreProperty(final IProperty<?> prop, final Block... blocks) {
        for (final Block block : blocks) {
            if (block != null && block != Blocks.field_150350_a) {
                ModelLoader.setCustomStateMapper(block, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { prop }).func_178441_a());
            }
        }
    }
    
    static {
        ClientProxy.minecraft = Minecraft.func_71410_x();
        FAUCET_CLAY = Util.getResource("faucet_clay");
        CHANNEL_CLAY = Util.getResource("channel_clay");
    }
}
