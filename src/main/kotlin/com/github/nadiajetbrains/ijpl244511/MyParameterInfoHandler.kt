package com.github.nadiajetbrains.ijpl244511

import com.intellij.lang.parameterInfo.*
import com.intellij.psi.PsiElement

class MyParameterInfoHandler : ParameterInfoHandler<PsiElement, String> {

    override fun findElementForParameterInfo(context: CreateParameterInfoContext): PsiElement? {
        val element = context.file.findElementAt(context.offset) ?: return null
        context.itemsToShow = arrayOf("Hello from MyParameterInfoHandler: param1, param2, param3")
        return element
    }

    override fun showParameterInfo(element: PsiElement, context: CreateParameterInfoContext) {
        context.showHint(element, element.textRange.startOffset, this)
    }

    override fun findElementForUpdatingParameterInfo(context: UpdateParameterInfoContext): PsiElement? {
        return context.file.findElementAt(context.offset)
    }

    override fun updateParameterInfo(parameterOwner: PsiElement, context: UpdateParameterInfoContext) {
        context.setParameterOwner(parameterOwner)
    }

    override fun updateUI(p: String?, context: ParameterInfoUIContext) {
        if (p != null) {
            context.setupUIComponentPresentation(
                p,
                -1,
                -1,
                false,
                false,
                false,
                context.defaultParameterColor
            )
        }
    }
}
