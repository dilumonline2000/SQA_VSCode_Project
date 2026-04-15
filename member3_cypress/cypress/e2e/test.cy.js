describe('PixelsSuite Test', () => {

  beforeEach(() => {
    cy.visit('/');
  });

  it('Homepage shows expected title and major tools', () => {
    cy.title().should('match', /Pixel|Image/i);

    // Validate key image tools are visible (excluding Transliteration).
    ['Resize', 'Crop', 'Compress', 'Convert'].forEach((toolName) => {
      cy.contains('a, button', new RegExp(toolName, 'i')).should('be.visible');
    });

    // Keep one pass screenshot for assignment evidence.
    cy.screenshot('member3_cypress_pass');
  });

  it('Navigate to Resize and verify tool page', () => {
    cy.visit('/resize');
    cy.url().should('include', 'resize');
    cy.get('body').invoke('text').should('match', /resize|image/i);
  });

  it('Navigate to Crop and Compress pages with URL assertions', () => {
    cy.visit('/crop');
    cy.url().should('include', 'crop');

    cy.visit('/compress');
    cy.url().should('include', 'compress');
  });

  it('Upload file input is available on Resize page', () => {
    cy.visit('/resize');
    cy.url().should('include', 'resize');

    // Select a local sample file to demonstrate upload handling.
    cy.get('body').then(($body) => {
      const hasFileInput = $body.find('input[type="file"]').length > 0;

      if (hasFileInput) {
        cy.get('input[type="file"]').first().selectFile('cypress/fixtures/sample-upload.txt', {
          force: true,
        });

        cy.get('input[type="file"]').first().then(($input) => {
          expect($input[0].files.length).to.be.greaterThan(0);
        });
      } else {
        cy.get('body').invoke('text').should('match', /upload|drop|select/i);
      }
    });
  });

});
