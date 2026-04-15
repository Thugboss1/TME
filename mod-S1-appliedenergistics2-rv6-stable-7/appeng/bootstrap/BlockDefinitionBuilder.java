// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap;

import net.minecraftforge.registries.IForgeRegistry;
import javax.annotation.Nullable;
import appeng.block.AEBaseItemBlock;
import appeng.block.AEBaseBlock;
import appeng.core.features.BlockDefinition;
import appeng.core.features.IStackSrc;
import net.minecraft.tileentity.TileEntity;
import appeng.tile.AEBaseTile;
import appeng.core.features.BlockStackSrc;
import appeng.core.features.ActivityState;
import net.minecraftforge.registries.IForgeRegistryEntry;
import appeng.block.AEBaseTileBlock;
import appeng.core.features.TileDefinition;
import appeng.core.AEConfig;
import appeng.api.definitions.IBlockDefinition;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import java.util.Collections;
import appeng.util.Platform;
import appeng.core.CreativeTab;
import java.util.ArrayList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemBlock;
import java.util.function.Function;
import appeng.bootstrap.definitions.TileEntityDefinition;
import net.minecraft.creativetab.CreativeTabs;
import appeng.core.features.AEFeature;
import java.util.EnumSet;
import net.minecraft.item.Item;
import java.util.function.BiFunction;
import java.util.List;
import net.minecraft.block.Block;
import java.util.function.Supplier;

class BlockDefinitionBuilder implements IBlockBuilder
{
    private final FeatureFactory factory;
    private final String registryName;
    private final Supplier<? extends Block> blockSupplier;
    private final List<BiFunction<Block, Item, IBootstrapComponent>> bootstrapComponents;
    private final EnumSet<AEFeature> features;
    private CreativeTabs creativeTab;
    private TileEntityDefinition tileEntityDefinition;
    private boolean disableItem;
    private Function<Block, ItemBlock> itemFactory;
    @SideOnly(Side.CLIENT)
    private BlockRendering blockRendering;
    @SideOnly(Side.CLIENT)
    private ItemRendering itemRendering;
    
    BlockDefinitionBuilder(final FeatureFactory factory, final String id, final Supplier<? extends Block> blockSupplier) {
        this.bootstrapComponents = new ArrayList<BiFunction<Block, Item, IBootstrapComponent>>();
        this.features = EnumSet.noneOf(AEFeature.class);
        this.creativeTab = CreativeTab.instance;
        this.disableItem = false;
        this.factory = factory;
        this.registryName = id;
        this.blockSupplier = blockSupplier;
        if (Platform.isClient()) {
            this.blockRendering = new BlockRendering();
            this.itemRendering = new ItemRendering();
        }
    }
    
    @Override
    public BlockDefinitionBuilder bootstrap(final BiFunction<Block, Item, IBootstrapComponent> callback) {
        this.bootstrapComponents.add(callback);
        return this;
    }
    
    @Override
    public IBlockBuilder features(final AEFeature... features) {
        this.features.clear();
        this.addFeatures(features);
        return this;
    }
    
    @Override
    public IBlockBuilder addFeatures(final AEFeature... features) {
        Collections.addAll(this.features, features);
        return this;
    }
    
    @Override
    public BlockDefinitionBuilder rendering(final BlockRenderingCustomizer callback) {
        if (Platform.isClient()) {
            this.customizeForClient(callback);
        }
        return this;
    }
    
    @Override
    public IBlockBuilder tileEntity(final TileEntityDefinition tileEntityDefinition) {
        this.tileEntityDefinition = tileEntityDefinition;
        return this;
    }
    
    @Override
    public IBlockBuilder useCustomItemModel() {
        this.rendering((BlockRenderingCustomizer)new BlockRenderingCustomizer() {
            @SideOnly(Side.CLIENT)
            @Override
            public void customize(final IBlockRendering rendering, final IItemRendering itemRendering) {
                final ModelResourceLocation model = new ModelResourceLocation(new ResourceLocation("appliedenergistics2", BlockDefinitionBuilder.this.registryName), "inventory");
                itemRendering.model(model).variants((ResourceLocation)model);
            }
        });
        return this;
    }
    
    @Override
    public IBlockBuilder item(final Function<Block, ItemBlock> factory) {
        this.itemFactory = factory;
        return this;
    }
    
    @Override
    public IBlockBuilder disableItem() {
        this.disableItem = true;
        return this;
    }
    
    @SideOnly(Side.CLIENT)
    private void customizeForClient(final BlockRenderingCustomizer callback) {
        callback.customize(this.blockRendering, this.itemRendering);
    }
    
    @Override
    public <T extends IBlockDefinition> T build() {
        if (!AEConfig.instance().areFeaturesEnabled(this.features)) {
            return (T)new TileDefinition(this.registryName, null, null);
        }
        final Block block = (Block)this.blockSupplier.get();
        block.setRegistryName("appliedenergistics2", this.registryName);
        block.func_149663_c("appliedenergistics2." + this.registryName);
        final ItemBlock item = this.constructItemFromBlock(block);
        if (item != null) {
            item.setRegistryName("appliedenergistics2", this.registryName);
        }
        this.factory.addBootstrapComponent((side, registry) -> registry.register((IForgeRegistryEntry)block));
        if (item != null) {
            this.factory.addBootstrapComponent((side, registry) -> registry.register((IForgeRegistryEntry)item));
        }
        block.func_149647_a(this.creativeTab);
        this.bootstrapComponents.forEach(component -> this.factory.addBootstrapComponent(component.apply(block, item)));
        if (this.tileEntityDefinition != null && block instanceof AEBaseTileBlock) {
            ((AEBaseTileBlock)block).setTileEntity(this.tileEntityDefinition.getTileEntityClass());
            if (this.tileEntityDefinition.getName() == null) {
                this.tileEntityDefinition.setName(this.registryName);
            }
        }
        if (Platform.isClient()) {
            if (block instanceof AEBaseTileBlock) {
                final AEBaseTileBlock tileBlock = (AEBaseTileBlock)block;
                this.blockRendering.apply(this.factory, block, tileBlock.getTileEntityClass());
            }
            else {
                this.blockRendering.apply(this.factory, block, null);
            }
            if (item != null) {
                this.itemRendering.apply(this.factory, (Item)item);
            }
        }
        if (block instanceof AEBaseTileBlock) {
            this.factory.addBootstrapComponent(side -> AEBaseTile.registerTileItem((this.tileEntityDefinition == null) ? ((AEBaseTileBlock)block).getTileEntityClass() : this.tileEntityDefinition.getTileEntityClass(), new BlockStackSrc(block, 0, ActivityState.Enabled)));
            if (this.tileEntityDefinition != null) {
                this.factory.tileEntityComponent.addTileEntity(this.tileEntityDefinition);
            }
            return (T)new TileDefinition(this.registryName, (AEBaseTileBlock)block, item);
        }
        return (T)new BlockDefinition(this.registryName, block, item);
    }
    
    @Nullable
    private ItemBlock constructItemFromBlock(final Block block) {
        if (this.disableItem) {
            return null;
        }
        if (this.itemFactory != null) {
            return this.itemFactory.apply(block);
        }
        if (block instanceof AEBaseBlock) {
            return new AEBaseItemBlock(block);
        }
        return new ItemBlock(block);
    }
}
