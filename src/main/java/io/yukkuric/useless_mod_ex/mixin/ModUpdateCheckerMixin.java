package io.yukkuric.useless_mod_ex.mixin;

import com.sorrowmist.useless.client.update.ModUpdateChecker;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ModUpdateChecker.class})
public abstract class ModUpdateCheckerMixin {
    // HEAD 拦截：不发起版本检查，也不会产生聊天栏的更新提示
    @Inject(method = {"checkOnLogin"}, at = {@At("HEAD")}, cancellable = true)
    private static void uselessModEx$disableUpdateCheck(LocalPlayer player, CallbackInfo ci) {
        ci.cancel();
    }
}
