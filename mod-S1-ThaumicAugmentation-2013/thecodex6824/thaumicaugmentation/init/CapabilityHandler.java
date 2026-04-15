// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.init;

import thecodex6824.thaumicaugmentation.api.ward.storage.CapabilityWardStorage;
import thecodex6824.thaumicaugmentation.api.ward.storage.WardStorageClient;
import thecodex6824.thaumicaugmentation.api.world.capability.CapabilityFractureLocations;
import thecodex6824.thaumicaugmentation.common.world.feature.FractureUtils;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import net.minecraft.world.chunk.Chunk;
import thecodex6824.thaumicaugmentation.api.entity.CapabilityPortalState;
import thecodex6824.thaumicaugmentation.common.capability.provider.SimpleCapabilityProvider;
import thecodex6824.thaumicaugmentation.api.impetus.CapabilityImpetusStorage;
import thaumcraft.common.entities.EntityFluxRift;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import thecodex6824.thaumicaugmentation.common.capability.provider.SimpleCapabilityProviderNoSave;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugment;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thecodex6824.thaumicaugmentation.client.renderer.AugmentRenderer;
import net.minecraft.item.ItemBanner;
import thecodex6824.thaumicaugmentation.api.augment.builder.IElytraHarnessAugment;
import net.minecraft.util.ResourceLocation;
import thaumcraft.common.blocks.basic.BlockBannerTCItem;
import net.minecraft.item.ItemBlock;
import thaumcraft.api.blocks.BlocksTC;
import net.minecraft.init.Items;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.api.item.IWardAuthenticator;
import java.util.UUID;
import thecodex6824.thaumicaugmentation.api.ward.entity.IWardOwnerProvider;
import thecodex6824.thaumicaugmentation.api.item.ImpetusLinker;
import thecodex6824.thaumicaugmentation.api.item.IImpetusLinker;
import thecodex6824.thaumicaugmentation.api.item.BiomeSelector;
import thecodex6824.thaumicaugmentation.api.item.IBiomeSelector;
import thecodex6824.thaumicaugmentation.api.tile.RiftJar;
import thecodex6824.thaumicaugmentation.api.tile.IRiftJar;
import thecodex6824.thaumicaugmentation.api.impetus.node.prefab.ImpetusNode;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusNode;
import thecodex6824.thaumicaugmentation.common.capability.MorphicTool;
import thecodex6824.thaumicaugmentation.api.item.IMorphicTool;
import thecodex6824.thaumicaugmentation.api.entity.PortalState;
import thecodex6824.thaumicaugmentation.api.entity.IPortalState;
import net.minecraft.tileentity.TileEntity;
import thecodex6824.thaumicaugmentation.api.ward.tile.WardedTile;
import thecodex6824.thaumicaugmentation.api.ward.tile.IWardedTile;
import thecodex6824.thaumicaugmentation.api.ward.storage.WardStorageServer;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorage;
import thecodex6824.thaumicaugmentation.api.world.capability.FractureLocations;
import thecodex6824.thaumicaugmentation.api.world.capability.IFractureLocations;
import thecodex6824.thaumicaugmentation.api.ward.tile.WardedInventory;
import thecodex6824.thaumicaugmentation.api.ward.tile.IWardedInventory;
import thecodex6824.thaumicaugmentation.api.impetus.FluxRiftImpetusStorage;
import thecodex6824.thaumicaugmentation.api.impetus.ImpetusStorage;
import thecodex6824.thaumicaugmentation.api.impetus.IImpetusStorage;
import thecodex6824.thaumicaugmentation.api.augment.AugmentableItem;
import thecodex6824.thaumicaugmentation.api.augment.IAugmentableItem;
import java.util.concurrent.Callable;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import thecodex6824.thaumicaugmentation.api.augment.Augment;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.augment.IAugment;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicaugmentation")
public final class CapabilityHandler
{
    private CapabilityHandler() {
    }
    
    public static void preInit() {
        CapabilityManager.INSTANCE.register((Class)IAugment.class, (Capability.IStorage)new Capability.IStorage<IAugment>() {
            public void readNBT(final Capability<IAugment> capability, final IAugment instance, final EnumFacing side, final NBTBase nbt) {
                if (!(instance instanceof Augment) || !(nbt instanceof NBTTagCompound)) {
                    throw new UnsupportedOperationException("Can't deserialize non-API implementation");
                }
                ((Augment)instance).deserializeNBT((NBTTagCompound)nbt);
            }
            
            @Nullable
            public NBTBase writeNBT(final Capability<IAugment> capability, final IAugment instance, final EnumFacing side) {
                if (!(instance instanceof Augment)) {
                    throw new UnsupportedOperationException("Can't serialize non-API implementation");
                }
                return (NBTBase)((Augment)instance).serializeNBT();
            }
        }, (Callable)Augment::new);
        CapabilityManager.INSTANCE.register((Class)IAugmentableItem.class, (Capability.IStorage)new Capability.IStorage<IAugmentableItem>() {
            public void readNBT(final Capability<IAugmentableItem> capability, final IAugmentableItem instance, final EnumFacing side, final NBTBase nbt) {
                if (!(instance instanceof AugmentableItem) || !(nbt instanceof NBTTagCompound)) {
                    throw new UnsupportedOperationException("Can't deserialize non-API implementation");
                }
                ((AugmentableItem)instance).deserializeNBT((NBTTagCompound)nbt);
            }
            
            @Nullable
            public NBTBase writeNBT(final Capability<IAugmentableItem> capability, final IAugmentableItem instance, final EnumFacing side) {
                if (!(instance instanceof AugmentableItem)) {
                    throw new UnsupportedOperationException("Can't serialize non-API implementation");
                }
                return (NBTBase)((AugmentableItem)instance).serializeNBT();
            }
        }, () -> new AugmentableItem(3));
        CapabilityManager.INSTANCE.register((Class)IImpetusStorage.class, (Capability.IStorage)new Capability.IStorage<IImpetusStorage>() {
            public void readNBT(final Capability<IImpetusStorage> capability, final IImpetusStorage instance, final EnumFacing side, final NBTBase nbt) {
                if ((!(instance instanceof ImpetusStorage) && !(instance instanceof FluxRiftImpetusStorage)) || !(nbt instanceof NBTTagCompound)) {
                    throw new UnsupportedOperationException("Can't deserialize non-API implementation");
                }
                if (instance instanceof ImpetusStorage) {
                    ((ImpetusStorage)instance).deserializeNBT((NBTTagCompound)nbt);
                }
            }
            
            @Nullable
            public NBTBase writeNBT(final Capability<IImpetusStorage> capability, final IImpetusStorage instance, final EnumFacing side) {
                if (!(instance instanceof ImpetusStorage) && !(instance instanceof FluxRiftImpetusStorage)) {
                    throw new UnsupportedOperationException("Can't serialize non-API implementation");
                }
                return (NBTBase)((instance instanceof ImpetusStorage) ? ((ImpetusStorage)instance).serializeNBT() : new NBTTagCompound());
            }
        }, () -> new ImpetusStorage(1000L));
        CapabilityManager.INSTANCE.register((Class)IWardedInventory.class, (Capability.IStorage)new Capability.IStorage<IWardedInventory>() {
            public void readNBT(final Capability<IWardedInventory> capability, final IWardedInventory instance, final EnumFacing side, final NBTBase nbt) {
                if (!(instance instanceof WardedInventory) || !(nbt instanceof NBTTagCompound)) {
                    throw new UnsupportedOperationException("Can't deserialize non-API implementation");
                }
                ((WardedInventory)instance).deserializeNBT((NBTTagCompound)nbt);
            }
            
            @Nullable
            public NBTBase writeNBT(final Capability<IWardedInventory> capability, final IWardedInventory instance, final EnumFacing side) {
                if (!(instance instanceof WardedInventory)) {
                    throw new UnsupportedOperationException("Can't serialize non-API implementation");
                }
                return (NBTBase)((WardedInventory)instance).serializeNBT();
            }
        }, () -> new WardedInventory(3));
        CapabilityManager.INSTANCE.register((Class)IFractureLocations.class, (Capability.IStorage)new Capability.IStorage<IFractureLocations>() {
            public void readNBT(final Capability<IFractureLocations> capability, final IFractureLocations instance, final EnumFacing side, final NBTBase nbt) {
                if (!(instance instanceof FractureLocations) || !(nbt instanceof NBTTagCompound)) {
                    throw new UnsupportedOperationException("Can't deserialize non-API implementation");
                }
                ((FractureLocations)instance).deserializeNBT((NBTTagCompound)nbt);
            }
            
            @Nullable
            public NBTBase writeNBT(final Capability<IFractureLocations> capability, final IFractureLocations instance, final EnumFacing side) {
                if (!(instance instanceof FractureLocations)) {
                    throw new UnsupportedOperationException("Can't serialize non-API implementation");
                }
                return (NBTBase)((FractureLocations)instance).serializeNBT();
            }
        }, (Callable)FractureLocations::new);
        CapabilityManager.INSTANCE.register((Class)IWardStorage.class, (Capability.IStorage)new Capability.IStorage<IWardStorage>() {
            public void readNBT(final Capability<IWardStorage> capability, final IWardStorage instance, final EnumFacing side, final NBTBase nbt) {
                if (!(instance instanceof WardStorageServer) || !(nbt instanceof NBTTagCompound)) {
                    throw new UnsupportedOperationException("Can't deserialize non-API implementation (or non-server implementations)");
                }
                ((WardStorageServer)instance).deserializeNBT((NBTTagCompound)nbt);
            }
            
            @Nullable
            public NBTBase writeNBT(final Capability<IWardStorage> capability, final IWardStorage instance, final EnumFacing side) {
                if (!(instance instanceof WardStorageServer)) {
                    throw new UnsupportedOperationException("Can't serialize non-API implementation (or non-server implementations)");
                }
                return (NBTBase)((WardStorageServer)instance).serializeNBT();
            }
        }, (Callable)WardStorageServer::new);
        CapabilityManager.INSTANCE.register((Class)IWardedTile.class, (Capability.IStorage)new Capability.IStorage<IWardedTile>() {
            public void readNBT(final Capability<IWardedTile> capability, final IWardedTile instance, final EnumFacing side, final NBTBase nbt) {
                if (!(instance instanceof WardedTile) || !(nbt instanceof NBTTagCompound)) {
                    throw new UnsupportedOperationException("Can't deserialize non-API implementation");
                }
                ((WardedTile)instance).deserializeNBT((NBTTagCompound)nbt);
            }
            
            @Nullable
            public NBTBase writeNBT(final Capability<IWardedTile> capability, final IWardedTile instance, final EnumFacing side) {
                if (!(instance instanceof WardedTile)) {
                    throw new UnsupportedOperationException("Can't serialize non-API implementation");
                }
                return (NBTBase)((WardedTile)instance).serializeNBT();
            }
        }, () -> new WardedTile(null));
        CapabilityManager.INSTANCE.register((Class)IPortalState.class, (Capability.IStorage)new Capability.IStorage<IPortalState>() {
            public void readNBT(final Capability<IPortalState> capability, final IPortalState instance, final EnumFacing side, final NBTBase nbt) {
                if (!(instance instanceof PortalState) || !(nbt instanceof NBTTagCompound)) {
                    throw new UnsupportedOperationException("Can't deserialize non-API implementation");
                }
                ((PortalState)instance).deserializeNBT((NBTTagCompound)nbt);
            }
            
            @Nullable
            public NBTBase writeNBT(final Capability<IPortalState> capability, final IPortalState instance, final EnumFacing side) {
                if (!(instance instanceof PortalState)) {
                    throw new UnsupportedOperationException("Can't serialize non-API implementation");
                }
                return (NBTBase)((PortalState)instance).serializeNBT();
            }
        }, (Callable)PortalState::new);
        CapabilityManager.INSTANCE.register((Class)IMorphicTool.class, (Capability.IStorage)new Capability.IStorage<IMorphicTool>() {
            public void readNBT(final Capability<IMorphicTool> capability, final IMorphicTool instance, final EnumFacing side, final NBTBase nbt) {
                if (!(instance instanceof MorphicTool) || !(nbt instanceof NBTTagCompound)) {
                    throw new UnsupportedOperationException("Can't deserialize non-API implementation");
                }
                ((MorphicTool)instance).deserializeNBT((NBTTagCompound)nbt);
            }
            
            @Nullable
            public NBTBase writeNBT(final Capability<IMorphicTool> capability, final IMorphicTool instance, final EnumFacing side) {
                if (!(instance instanceof MorphicTool)) {
                    throw new UnsupportedOperationException("Can't serialize non-API implementation");
                }
                return (NBTBase)((MorphicTool)instance).serializeNBT();
            }
        }, (Callable)MorphicTool::new);
        CapabilityManager.INSTANCE.register((Class)IImpetusNode.class, (Capability.IStorage)new Capability.IStorage<IImpetusNode>() {
            public void readNBT(final Capability<IImpetusNode> capability, final IImpetusNode instance, final EnumFacing side, final NBTBase nbt) {
                if (!(instance instanceof ImpetusNode) || !(nbt instanceof NBTTagCompound)) {
                    throw new UnsupportedOperationException("Can't deserialize non-API implementation");
                }
                ((WardedTile)instance).deserializeNBT((NBTTagCompound)nbt);
            }
            
            @Nullable
            public NBTBase writeNBT(final Capability<IImpetusNode> capability, final IImpetusNode instance, final EnumFacing side) {
                if (!(instance instanceof ImpetusNode)) {
                    throw new UnsupportedOperationException("Can't serialize non-API implementation");
                }
                return (NBTBase)((ImpetusNode)instance).serializeNBT();
            }
        }, () -> new ImpetusNode(Integer.MAX_VALUE, Integer.MAX_VALUE));
        CapabilityManager.INSTANCE.register((Class)IRiftJar.class, (Capability.IStorage)new Capability.IStorage<IRiftJar>() {
            public void readNBT(final Capability<IRiftJar> capability, final IRiftJar instance, final EnumFacing side, final NBTBase nbt) {
                if (!(instance instanceof RiftJar) || !(nbt instanceof NBTTagCompound)) {
                    throw new UnsupportedOperationException("Can't deserialize non-API implementation");
                }
                ((RiftJar)instance).deserializeNBT((NBTTagCompound)nbt);
            }
            
            @Nullable
            public NBTBase writeNBT(final Capability<IRiftJar> capability, final IRiftJar instance, final EnumFacing side) {
                if (!(instance instanceof RiftJar)) {
                    throw new UnsupportedOperationException("Can't serialize non-API implementation");
                }
                return (NBTBase)((RiftJar)instance).serializeNBT();
            }
        }, (Callable)RiftJar::new);
        CapabilityManager.INSTANCE.register((Class)IBiomeSelector.class, (Capability.IStorage)new Capability.IStorage<IBiomeSelector>() {
            public void readNBT(final Capability<IBiomeSelector> capability, final IBiomeSelector instance, final EnumFacing side, final NBTBase nbt) {
                if (!(instance instanceof BiomeSelector) || !(nbt instanceof NBTTagCompound)) {
                    throw new UnsupportedOperationException("Can't deserialize non-API implementation");
                }
                ((BiomeSelector)instance).deserializeNBT((NBTTagCompound)nbt);
            }
            
            @Nullable
            public NBTBase writeNBT(final Capability<IBiomeSelector> capability, final IBiomeSelector instance, final EnumFacing side) {
                if (!(instance instanceof BiomeSelector)) {
                    throw new UnsupportedOperationException("Can't serialize non-API implementation");
                }
                return (NBTBase)((BiomeSelector)instance).serializeNBT();
            }
        }, (Callable)BiomeSelector::new);
        CapabilityManager.INSTANCE.register((Class)IImpetusLinker.class, (Capability.IStorage)new Capability.IStorage<IImpetusLinker>() {
            public void readNBT(final Capability<IImpetusLinker> capability, final IImpetusLinker instance, final EnumFacing side, final NBTBase nbt) {
                if (!(instance instanceof ImpetusLinker) || !(nbt instanceof NBTTagCompound)) {
                    throw new UnsupportedOperationException("Can't deserialize non-API implementation");
                }
                ((ImpetusLinker)instance).deserializeNBT((NBTTagCompound)nbt);
            }
            
            @Nullable
            public NBTBase writeNBT(final Capability<IImpetusLinker> capability, final IImpetusLinker instance, final EnumFacing side) {
                if (!(instance instanceof ImpetusLinker)) {
                    throw new UnsupportedOperationException("Can't serialize non-API implementation");
                }
                return (NBTBase)((ImpetusLinker)instance).serializeNBT();
            }
        }, (Callable)ImpetusLinker::new);
        CapabilityManager.INSTANCE.register((Class)IWardOwnerProvider.class, (Capability.IStorage)new Capability.IStorage<IWardOwnerProvider>() {
            public void readNBT(final Capability<IWardOwnerProvider> capability, final IWardOwnerProvider instance, final EnumFacing side, final NBTBase nbt) {
            }
            
            @Nullable
            public NBTBase writeNBT(final Capability<IWardOwnerProvider> capability, final IWardOwnerProvider instance, final EnumFacing side) {
                return null;
            }
        }, () -> new IWardOwnerProvider() {
            @Nullable
            @Override
            public UUID getWardOwnerUUID() {
                return null;
            }
        });
        CapabilityManager.INSTANCE.register((Class)IWardAuthenticator.class, (Capability.IStorage)new Capability.IStorage<IWardAuthenticator>() {
            public void readNBT(final Capability<IWardAuthenticator> capability, final IWardAuthenticator instance, final EnumFacing side, final NBTBase nbt) {
            }
            
            @Nullable
            public NBTBase writeNBT(final Capability<IWardAuthenticator> capability, final IWardAuthenticator instance, final EnumFacing side) {
                return null;
            }
        }, () -> new IWardAuthenticator() {
            @Override
            public boolean permitsUsage(final IWardedTile tile, final ItemStack stack, final EntityLivingBase user) {
                return false;
            }
        });
    }
    
    @SubscribeEvent
    public static void onAttachCapabilitiesItemStack(final AttachCapabilitiesEvent<ItemStack> event) {
        if (((ItemStack)event.getObject()).func_77973_b() == Items.field_179564_cE || ((ItemStack)event.getObject()).func_77973_b() == ItemBlock.func_150898_a(BlocksTC.bannerCrimsonCult) || ((ItemStack)event.getObject()).func_77973_b() instanceof BlockBannerTCItem) {
            event.addCapability(new ResourceLocation("thaumicaugmentation", "elytra_harness_augment"), (ICapabilityProvider)new SimpleCapabilityProviderNoSave(new IElytraHarnessAugment() {
                @Override
                public boolean isCosmetic() {
                    return true;
                }
                
                @SideOnly(Side.CLIENT)
                @Override
                public int getCosmeticItemTint() {
                    if (((ItemStack)event.getObject()).func_77973_b() == Items.field_179564_cE) {
                        return ItemBanner.func_179225_h((ItemStack)event.getObject()).func_193350_e();
                    }
                    if (((ItemStack)event.getObject()).func_77973_b() == ItemBlock.func_150898_a(BlocksTC.bannerCrimsonCult)) {
                        return 16711680;
                    }
                    if (((ItemStack)event.getObject()).func_77973_b() instanceof BlockBannerTCItem) {
                        return AugmentRenderer.colorFromThaumcraftBanner(((BlockBannerTCItem)((ItemStack)event.getObject()).func_77973_b()).func_179223_d()).func_193350_e();
                    }
                    return -1;
                }
                
                @SideOnly(Side.CLIENT)
                @Override
                public void render(final ItemStack stack, final RenderPlayer renderer, final ModelBiped base, final EntityPlayer player, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
                    AugmentRenderer.renderBanner(stack, renderer, base, player, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scale);
                }
                
                @SideOnly(Side.CLIENT)
                @Override
                public void renderFlightParticles(final ItemStack cosmetic, final RenderPlayer renderer, final ModelBiped base, final EntityPlayer player, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
                    AugmentRenderer.renderBannerParticle(cosmetic, renderer, base, player, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scale);
                }
            }, (net.minecraftforge.common.capabilities.Capability<Object>)CapabilityAugment.AUGMENT));
        }
    }
    
    @SubscribeEvent
    public static void onAttachCapabilitiesEntity(final AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof EntityFluxRift) {
            event.addCapability(new ResourceLocation("thaumicaugmentation", "rift_energy_storage"), (ICapabilityProvider)new SimpleCapabilityProvider(new FluxRiftImpetusStorage((EntityFluxRift)event.getObject()), (net.minecraftforge.common.capabilities.Capability<Object>)CapabilityImpetusStorage.IMPETUS_STORAGE));
        }
        event.addCapability(new ResourceLocation("thaumicaugmentation", "portal_state"), (ICapabilityProvider)new SimpleCapabilityProvider(new PortalState(), (net.minecraftforge.common.capabilities.Capability<Object>)CapabilityPortalState.PORTAL_STATE));
    }
    
    @SubscribeEvent
    public static void onAttachCapabilitiesChunk(final AttachCapabilitiesEvent<Chunk> event) {
        if (!TAConfig.disableEmptiness.getValue() && ((Chunk)event.getObject()).func_177412_p() != null && FractureUtils.isDimAllowedForLinking(((Chunk)event.getObject()).func_177412_p().field_73011_w.getDimension())) {
            event.addCapability(new ResourceLocation("thaumicaugmentation", "fracture_location"), (ICapabilityProvider)new SimpleCapabilityProvider(new FractureLocations((Chunk)event.getObject()), (net.minecraftforge.common.capabilities.Capability<Object>)CapabilityFractureLocations.FRACTURE_LOCATIONS));
        }
        if (!TAConfig.disableWardFocus.getValue() && ((Chunk)event.getObject()).func_177412_p() != null) {
            event.addCapability(new ResourceLocation("thaumicaugmentation", "ward_storage"), (ICapabilityProvider)new SimpleCapabilityProvider(((Chunk)event.getObject()).func_177412_p().field_72995_K ? new WardStorageClient() : new WardStorageServer(), (net.minecraftforge.common.capabilities.Capability<Object>)CapabilityWardStorage.WARD_STORAGE));
        }
    }
}
