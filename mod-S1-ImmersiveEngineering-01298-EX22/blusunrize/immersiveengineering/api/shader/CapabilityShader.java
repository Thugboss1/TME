// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.shader;

import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import java.util.concurrent.Callable;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;

public class CapabilityShader
{
    @CapabilityInject(ShaderWrapper.class)
    public static Capability<ShaderWrapper> SHADER_CAPABILITY;
    public static IUnlistedProperty<ShaderWrapper> BLOCKSTATE_PROPERTY;
    
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)ShaderWrapper.class, (Capability.IStorage)new Capability.IStorage<ShaderWrapper>() {
            public NBTBase writeNBT(final Capability<ShaderWrapper> capability, final ShaderWrapper instance, final EnumFacing side) {
                final NBTTagCompound nbt = new NBTTagCompound();
                final ItemStack shader = instance.getShaderItem();
                if (!shader.func_190926_b()) {
                    shader.func_77955_b(nbt);
                }
                else {
                    nbt.func_74778_a("IE:NoShader", "");
                }
                nbt.func_74778_a("IE:ShaderType", instance.getShaderType());
                return (NBTBase)nbt;
            }
            
            public void readNBT(final Capability<ShaderWrapper> capability, final ShaderWrapper instance, final EnumFacing side, final NBTBase nbt) {
                final NBTTagCompound tags = (NBTTagCompound)nbt;
                instance.setShaderType(tags.func_74779_i("IE:ShaderType"));
                if (!tags.func_74764_b("IE:NoShader")) {
                    instance.setShaderItem(new ItemStack(tags));
                }
            }
        }, (Callable)new Callable<ShaderWrapper>() {
            @Override
            public ShaderWrapper call() {
                return new ShaderWrapper_Direct("");
            }
        });
    }
    
    static {
        CapabilityShader.SHADER_CAPABILITY = null;
        CapabilityShader.BLOCKSTATE_PROPERTY = (IUnlistedProperty<ShaderWrapper>)new IUnlistedProperty<ShaderWrapper>() {
            public String getName() {
                return "shaderwrapper";
            }
            
            public boolean isValid(final ShaderWrapper value) {
                return true;
            }
            
            public Class<ShaderWrapper> getType() {
                return ShaderWrapper.class;
            }
            
            public String valueToString(final ShaderWrapper value) {
                return value.toString();
            }
        };
    }
    
    public abstract static class ShaderWrapper
    {
        protected String shaderType;
        
        public ShaderWrapper(final String type) {
            this.shaderType = type;
        }
        
        public void setShaderType(final String shaderType) {
            this.shaderType = shaderType;
        }
        
        public String getShaderType() {
            return this.shaderType;
        }
        
        public abstract void setShaderItem(@Nonnull final ItemStack p0);
        
        @Nonnull
        public abstract ItemStack getShaderItem();
    }
    
    public static class ShaderWrapper_Item extends ShaderWrapper
    {
        public static final String SHADER_NBT_KEY = "IE:Shader";
        protected final ItemStack container;
        
        public ShaderWrapper_Item(final String type, final ItemStack container) {
            super(type);
            this.container = container;
        }
        
        @Override
        public void setShaderItem(final ItemStack shader) {
            if (!this.container.func_77942_o()) {
                this.container.func_77982_d(new NBTTagCompound());
            }
            if (!shader.func_190926_b()) {
                final NBTTagCompound shaderTag = shader.func_77955_b(new NBTTagCompound());
                this.container.func_77978_p().func_74782_a("IE:Shader", (NBTBase)shaderTag);
            }
            else {
                this.container.func_77978_p().func_82580_o("IE:Shader");
            }
        }
        
        @Nullable
        @Override
        public ItemStack getShaderItem() {
            final NBTTagCompound tagCompound = this.container.func_77978_p();
            if (tagCompound == null || !tagCompound.func_74764_b("IE:Shader")) {
                return ItemStack.field_190927_a;
            }
            return new ItemStack(tagCompound.func_74775_l("IE:Shader"));
        }
    }
    
    public static class ShaderWrapper_Direct extends ShaderWrapper implements ICapabilityProvider, INBTSerializable<NBTTagCompound>
    {
        @Nonnull
        protected ItemStack shader;
        
        public ShaderWrapper_Direct(final String type) {
            super(type);
            this.shader = ItemStack.field_190927_a;
        }
        
        @Override
        public void setShaderItem(@Nonnull final ItemStack shader) {
            this.shader = shader;
        }
        
        @Nonnull
        @Override
        public ItemStack getShaderItem() {
            return this.shader;
        }
        
        public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
            return capability == CapabilityShader.SHADER_CAPABILITY;
        }
        
        public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
            if (capability == CapabilityShader.SHADER_CAPABILITY) {
                return (T)this;
            }
            return null;
        }
        
        public NBTTagCompound serializeNBT() {
            final NBTTagCompound nbt = new NBTTagCompound();
            final ItemStack shader = this.getShaderItem();
            if (!shader.func_190926_b()) {
                shader.func_77955_b(nbt);
            }
            else {
                nbt.func_74778_a("IE:NoShader", "");
            }
            nbt.func_74778_a("IE:ShaderType", this.getShaderType());
            return nbt;
        }
        
        public void deserializeNBT(final NBTTagCompound nbt) {
            final NBTTagCompound tags = nbt;
            this.setShaderType(tags.func_74779_i("IE:ShaderType"));
            if (!tags.func_74764_b("IE:NoShader")) {
                this.setShaderItem(new ItemStack(tags));
            }
        }
    }
}
