// 
// Decompiled by Procyon v0.6.0
// 

package appeng.thirdparty.codechicken.lib.model.pipeline;

@FunctionalInterface
public interface IPipelineElementFactory<T extends IPipelineConsumer>
{
    T create();
}
