let properties = [];

exports.addProperty = (req, res) => {
  const property = {
    _id: Date.now().toString(),
    ...req.body,
    status: 'Available',
  };
  properties.push(property);
  res.status(201).json(property);
};

exports.getProperties = (req, res) => {
  res.json(properties);
};
