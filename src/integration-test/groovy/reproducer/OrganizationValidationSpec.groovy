package reproducer

import grails.testing.mixin.integration.Integration
import grails.gorm.transactions.Transactional
import spock.lang.Specification

@Integration
@Transactional
class OrganizationValidationSpec extends Specification {

    void 'saving an organization without its required name fails validation before insert'() {
        when:
        Organization organization = new Organization().save()

        then:
        organization == null
    }
}
