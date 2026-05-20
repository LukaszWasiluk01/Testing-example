CREATE TABLE contact_details (
  id BIGSERIAL PRIMARY KEY,
  person_id BIGINT NOT NULL,
  contact_type VARCHAR(50) NOT NULL,
  contact_value VARCHAR(255) NOT NULL,
  CONSTRAINT fk_contact_person FOREIGN KEY (person_id) REFERENCES person (id)
);