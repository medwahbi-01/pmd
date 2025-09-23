package net.sourceforge.pmd.lang.apex.rule.security;

import java.util.Locale;

import net.sourceforge.pmd.lang.apex.ast.ASTMethodCallExpression;
import net.sourceforge.pmd.lang.apex.ast.ASTUserClass;
import net.sourceforge.pmd.lang.apex.rule.AbstractApexRule;
import net.sourceforge.pmd.lang.rule.RuleTargetSelector;

/**
 * Detects usage of HttpRequest.setEndpoint() — possible SSRF risk.
 */
public class ApexSSRFRiskRule extends AbstractApexRule {

    @Override
    protected RuleTargetSelector buildTargetSelector() {
        // On cible les classes utilisateur pour parcourir toutes leurs méthodes
        return RuleTargetSelector.forTypes(ASTUserClass.class);
    }

    @Override
    public Object visit(ASTUserClass node, Object data) {
        for (ASTMethodCallExpression call : node.descendants(ASTMethodCallExpression.class)) {
            String methodName = call.getMethodName();
            if ("setEndpoint".equalsIgnoreCase(methodName)) {
                asCtx(data).addViolation(call);
            } else {
                String img = call.getImage();
                if (img != null && img.toLowerCase(Locale.ROOT).contains("setendpoint")) {
                    asCtx(data).addViolation(call);
                }
            }
        }
        // ⚠️ pas de super.visit(node, data) ici
        return data;
    }
}
